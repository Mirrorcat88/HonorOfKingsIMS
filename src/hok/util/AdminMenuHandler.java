package hok.util;

import hok.enums.EquipmentType;
import hok.enums.HeroType;
import hok.enums.MatchResult;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;
import hok.service.AdminService;

import java.util.ArrayList;
import java.util.List;

public class AdminMenuHandler {
    private InputHelper inputHelper;
    private AdminService adminService;

    public AdminMenuHandler(InputHelper inputHelper, AdminService adminService) {
        this.inputHelper = inputHelper;
        this.adminService = adminService;
    }

    public void run() {
        boolean inAdminMenu = true;
        while (inAdminMenu) {
            showAdminMenu();
            int choice = inputHelper.readMenuChoice(0, 5);
            switch (choice) {
                case 1:
                    handlePlayers();
                    break;
                case 2:
                    handleHeroes();
                    break;
                case 3:
                    handleEquipment();
                    break;
                case 4:
                    handleTeams();
                    break;
                case 5:
                    handleMatchRecords();
                    break;
                case 0:
                    inAdminMenu = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private void showAdminMenu() {
        System.out.println();
        System.out.println("===== Admin Data Management =====");
        System.out.println("1. Manage Players");
        System.out.println("2. Manage Heroes");
        System.out.println("3. Manage Equipment");
        System.out.println("4. Manage Teams");
        System.out.println("5. Manage Match Records");
        System.out.println("0. Back to Main Menu");
    }

    private void showCrudMenu(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
        System.out.println("1. Add");
        System.out.println("2. Edit");
        System.out.println("3. Delete");
        System.out.println("4. List");
        System.out.println("0. Back");
    }

    private void handlePlayers() {
        boolean active = true;
        while (active) {
            showCrudMenu("Manage Players");
            int choice = inputHelper.readMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    System.out.println(adminService.addPlayer(readPlayer()));
                    break;
                case 2:
                    System.out.println(adminService.updatePlayer(readPlayer()));
                    break;
                case 3:
                    System.out.println(adminService.deletePlayer(inputHelper.readString("Player ID to delete: ")));
                    break;
                case 4:
                    System.out.println(adminService.listPlayers());
                    break;
                case 0:
                    active = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private void handleHeroes() {
        boolean active = true;
        while (active) {
            showCrudMenu("Manage Heroes");
            int choice = inputHelper.readMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    System.out.println(adminService.addHero(readHero()));
                    break;
                case 2:
                    System.out.println(adminService.updateHero(readHero()));
                    break;
                case 3:
                    System.out.println(adminService.deleteHero(inputHelper.readString("Hero ID to delete: ")));
                    break;
                case 4:
                    System.out.println(adminService.listHeroes());
                    break;
                case 0:
                    active = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private void handleEquipment() {
        boolean active = true;
        while (active) {
            showCrudMenu("Manage Equipment");
            int choice = inputHelper.readMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    System.out.println(adminService.addEquipment(readEquipment()));
                    break;
                case 2:
                    System.out.println(adminService.updateEquipment(readEquipment()));
                    break;
                case 3:
                    System.out.println(adminService.deleteEquipment(inputHelper.readString("Equipment ID to delete: ")));
                    break;
                case 4:
                    System.out.println(adminService.listEquipment());
                    break;
                case 0:
                    active = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private void handleTeams() {
        boolean active = true;
        while (active) {
            showCrudMenu("Manage Teams");
            int choice = inputHelper.readMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    System.out.println(adminService.addTeam(readTeam()));
                    break;
                case 2:
                    System.out.println(adminService.updateTeam(readTeam()));
                    break;
                case 3:
                    System.out.println(adminService.deleteTeam(inputHelper.readString("Team ID to delete: ")));
                    break;
                case 4:
                    System.out.println(adminService.listTeams());
                    break;
                case 0:
                    active = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private void handleMatchRecords() {
        boolean active = true;
        while (active) {
            showCrudMenu("Manage Match Records");
            int choice = inputHelper.readMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    System.out.println(adminService.addMatchRecord(readMatchRecord()));
                    break;
                case 2:
                    System.out.println(adminService.updateMatchRecord(readMatchRecord()));
                    break;
                case 3:
                    System.out.println(adminService.deleteMatchRecord(inputHelper.readString("Match ID to delete: ")));
                    break;
                case 4:
                    System.out.println(adminService.listMatchRecords());
                    break;
                case 0:
                    active = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private Player readPlayer() {
        String id = inputHelper.readString("Player ID: ");
        String name = inputHelper.readString("Name: ");
        String username = inputHelper.readString("Username: ");
        String password = inputHelper.readString("Password: ");
        int level = inputHelper.readInt("Level: ", 1, 100);
        String teamId = inputHelper.readString("Team ID: ");
        List<String> heroIds = readIdList("Owned hero IDs separated by | or comma: ");
        int matchCount = inputHelper.readInt("Match count: ", 0, 10000);
        int winCount = inputHelper.readInt("Win count: ", 0, matchCount);
        return new Player(id, name, username, password, level, teamId, heroIds, matchCount, winCount);
    }

    private Hero readHero() {
        String heroId = inputHelper.readString("Hero ID: ");
        String name = inputHelper.readString("Hero name: ");
        HeroType heroType = readHeroType();
        int difficulty = inputHelper.readInt("Difficulty (1-5): ", 1, 5);
        int attack = inputHelper.readInt("Attack: ", 0, 9999);
        int defense = inputHelper.readInt("Defense: ", 0, 9999);
        int health = inputHelper.readInt("Health: ", 1, 99999);
        List<String> equipmentIds = readIdList("Compatible equipment IDs separated by | or comma: ");
        return new Hero(heroId, name, heroType, difficulty, attack, defense, health, equipmentIds);
    }

    private Equipment readEquipment() {
        String equipmentId = inputHelper.readString("Equipment ID: ");
        String name = inputHelper.readString("Equipment name: ");
        EquipmentType equipmentType = readEquipmentType();
        int price = inputHelper.readInt("Price: ", 0, 100000);
        int usageCount = inputHelper.readInt("Usage count: ", 0, 100000);
        int ratingTimesTen = inputHelper.readInt("Average rating times 10 (0-50): ", 0, 50);
        String description = inputHelper.readString("Description: ");
        return new Equipment(equipmentId, name, equipmentType, price, usageCount, ratingTimesTen / 10.0, description);
    }

    private Team readTeam() {
        String teamId = inputHelper.readString("Team ID: ");
        String name = inputHelper.readString("Team name: ");
        String region = inputHelper.readString("Region: ");
        List<String> playerIds = readIdList("Player IDs separated by | or comma: ");
        return new Team(teamId, name, region, playerIds);
    }

    private MatchRecord readMatchRecord() {
        String matchId = inputHelper.readString("Match ID: ");
        String date = inputHelper.readString("Date (YYYY-MM-DD): ");
        String teamAId = inputHelper.readString("Team A ID: ");
        String teamBId = inputHelper.readString("Team B ID: ");
        String winningTeamId = inputHelper.readString("Winning team ID: ");
        MatchResult result = readMatchResult();
        List<String> heroIds = readIdList("Hero IDs separated by | or comma: ");
        List<String> playerIds = readIdList("Participant player IDs separated by | or comma: ");
        String mvpPlayerId = inputHelper.readString("MVP player ID: ");
        String notes = inputHelper.readString("Notes: ");
        return new MatchRecord(matchId, date, teamAId, teamBId, winningTeamId, result, heroIds, playerIds, mvpPlayerId, notes);
    }

    private HeroType readHeroType() {
        HeroType[] values = HeroType.values();
        for (int i = 0; i < values.length; i++) {
            System.out.println((i + 1) + ". " + values[i].getDisplayName());
        }
        int choice = inputHelper.readInt("Choose hero type: ", 1, values.length);
        return values[choice - 1];
    }

    private EquipmentType readEquipmentType() {
        EquipmentType[] values = EquipmentType.values();
        for (int i = 0; i < values.length; i++) {
            System.out.println((i + 1) + ". " + values[i].getDisplayName());
        }
        int choice = inputHelper.readInt("Choose equipment type: ", 1, values.length);
        return values[choice - 1];
    }

    private MatchResult readMatchResult() {
        MatchResult[] values = MatchResult.values();
        for (int i = 0; i < values.length; i++) {
            System.out.println((i + 1) + ". " + values[i].getDisplayName());
        }
        int choice = inputHelper.readInt("Choose match result: ", 1, values.length);
        return values[choice - 1];
    }

    private List<String> readIdList(String prompt) {
        return parseIdList(inputHelper.readString(prompt));
    }

    private List<String> parseIdList(String rawValue) {
        List<String> values = new ArrayList<>();
        if (rawValue == null || rawValue.trim().isEmpty()) {
            return values;
        }
        String[] parts = rawValue.split("[|,]");
        for (String part : parts) {
            String cleaned = part.trim();
            if (!cleaned.isEmpty() && !values.contains(cleaned)) {
                values.add(cleaned);
            }
        }
        return values;
    }
}
