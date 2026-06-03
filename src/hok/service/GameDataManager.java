package hok.service;

import hok.model.Admin;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;
import hok.util.DataInitializer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameDataManager {
    private List<Player> players;
    private List<Admin> admins;
    private List<Hero> heroes;
    private List<Equipment> equipment;
    private List<Team> teams;
    private List<MatchRecord> matchRecords;

    private Map<String, Player> playerById;
    private Map<String, Player> playerByName;
    private Map<String, Player> playerByUsername;
    private Map<String, Admin> adminByUsername;
    private Map<String, Team> teamById;
    private Map<String, Team> teamByName;
    private Map<String, Hero> heroById;
    private Map<String, Hero> heroByName;
    private Map<String, Equipment> equipmentById;
    private Map<String, Equipment> equipmentByName;
    private Map<String, MatchRecord> matchRecordById;

    public GameDataManager() {
        players = new ArrayList<>();
        admins = new ArrayList<>();
        heroes = new ArrayList<>();
        equipment = new ArrayList<>();
        teams = new ArrayList<>();
        matchRecords = new ArrayList<>();
        playerById = new HashMap<>();
        playerByName = new HashMap<>();
        playerByUsername = new HashMap<>();
        adminByUsername = new HashMap<>();
        teamById = new HashMap<>();
        teamByName = new HashMap<>();
        heroById = new HashMap<>();
        heroByName = new HashMap<>();
        equipmentById = new HashMap<>();
        equipmentByName = new HashMap<>();
        matchRecordById = new HashMap<>();
    }

    public void initializeData() {
        DataInitializer.initialize(this);
        refreshIndexes();
    }

    public void clearAllData() {
        players.clear();
        admins.clear();
        heroes.clear();
        equipment.clear();
        teams.clear();
        matchRecords.clear();
        refreshIndexes();
    }

    public void refreshIndexes() {
        playerById.clear();
        playerByName.clear();
        playerByUsername.clear();
        adminByUsername.clear();
        teamById.clear();
        teamByName.clear();
        heroById.clear();
        heroByName.clear();
        equipmentById.clear();
        equipmentByName.clear();
        matchRecordById.clear();

        for (Player player : players) {
            playerById.put(key(player.getId()), player);
            playerByName.put(key(player.getName()), player);
            playerByUsername.put(key(player.getUsername()), player);
        }
        for (Admin admin : admins) {
            adminByUsername.put(key(admin.getUsername()), admin);
        }
        for (Team team : teams) {
            teamById.put(key(team.getTeamId()), team);
            teamByName.put(key(team.getName()), team);
        }
        for (Hero hero : heroes) {
            heroById.put(key(hero.getHeroId()), hero);
            heroByName.put(key(hero.getName()), hero);
        }
        for (Equipment item : equipment) {
            equipmentById.put(key(item.getEquipmentId()), item);
            equipmentByName.put(key(item.getName()), item);
        }
        for (MatchRecord record : matchRecords) {
            matchRecordById.put(key(record.getMatchId()), record);
        }
    }

    public List<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    public List<Admin> getAllAdmins() {
        return new ArrayList<>(admins);
    }

    public List<Hero> getAllHeroes() {
        return new ArrayList<>(heroes);
    }

    public List<Equipment> getAllEquipment() {
        return new ArrayList<>(equipment);
    }

    public List<Team> getAllTeams() {
        return new ArrayList<>(teams);
    }

    public List<MatchRecord> getAllMatchRecords() {
        return new ArrayList<>(matchRecords);
    }

    public void setPlayers(List<Player> players) {
        this.players = safeCopy(players);
        refreshIndexes();
    }

    public void setAdmins(List<Admin> admins) {
        this.admins = safeCopy(admins);
        refreshIndexes();
    }

    public void setHeroes(List<Hero> heroes) {
        this.heroes = safeCopy(heroes);
        refreshIndexes();
    }

    public void setEquipment(List<Equipment> equipment) {
        this.equipment = safeCopy(equipment);
        refreshIndexes();
    }

    public void setTeams(List<Team> teams) {
        this.teams = safeCopy(teams);
        refreshIndexes();
    }

    public void setMatchRecords(List<MatchRecord> matchRecords) {
        this.matchRecords = safeCopy(matchRecords);
        refreshIndexes();
    }

    public Player findPlayerById(String id) {
        return playerById.get(key(id));
    }

    public Player findPlayerByName(String name) {
        return playerByName.get(key(name));
    }

    public Player findPlayerByUsername(String username) {
        return playerByUsername.get(key(username));
    }

    public Admin findAdminByUsername(String username) {
        return adminByUsername.get(key(username));
    }

    public Team findTeamById(String id) {
        return teamById.get(key(id));
    }

    public Team findTeamByName(String name) {
        return teamByName.get(key(name));
    }

    public Hero findHeroById(String id) {
        return heroById.get(key(id));
    }

    public Hero findHeroByName(String name) {
        return heroByName.get(key(name));
    }

    public Equipment findEquipmentById(String id) {
        return equipmentById.get(key(id));
    }

    public Equipment findEquipmentByName(String name) {
        return equipmentByName.get(key(name));
    }

    public MatchRecord findMatchRecordById(String id) {
        return matchRecordById.get(key(id));
    }

    public boolean addPlayer(Player player) {
        if (player == null || isBlank(player.getId()) || findPlayerById(player.getId()) != null) {
            return false;
        }
        if (!isBlank(player.getUsername()) && findPlayerByUsername(player.getUsername()) != null) {
            return false;
        }
        players.add(player);
        refreshIndexes();
        return true;
    }

    public boolean updatePlayer(Player updatedPlayer) {
        if (updatedPlayer == null || isBlank(updatedPlayer.getId())) {
            return false;
        }
        Player usernameOwner = findPlayerByUsername(updatedPlayer.getUsername());
        if (usernameOwner != null && !usernameOwner.getId().equalsIgnoreCase(updatedPlayer.getId())) {
            return false;
        }
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getId().equalsIgnoreCase(updatedPlayer.getId())) {
                players.set(i, updatedPlayer);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deletePlayer(String playerId) {
        boolean removed = players.removeIf(player -> player.getId().equalsIgnoreCase(clean(playerId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    public boolean addAdmin(Admin admin) {
        if (admin == null || isBlank(admin.getId()) || findAdminByUsername(admin.getUsername()) != null) {
            return false;
        }
        admins.add(admin);
        refreshIndexes();
        return true;
    }

    public boolean updateAdmin(Admin updatedAdmin) {
        if (updatedAdmin == null || isBlank(updatedAdmin.getUsername())) {
            return false;
        }
        for (int i = 0; i < admins.size(); i++) {
            if (admins.get(i).getId().equalsIgnoreCase(updatedAdmin.getId())) {
                admins.set(i, updatedAdmin);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deleteAdmin(String adminId) {
        boolean removed = admins.removeIf(admin -> admin.getId().equalsIgnoreCase(clean(adminId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    public boolean addHero(Hero hero) {
        if (hero == null || isBlank(hero.getHeroId()) || findHeroById(hero.getHeroId()) != null) {
            return false;
        }
        heroes.add(hero);
        refreshIndexes();
        return true;
    }

    public boolean updateHero(Hero updatedHero) {
        if (updatedHero == null || isBlank(updatedHero.getHeroId())) {
            return false;
        }
        for (int i = 0; i < heroes.size(); i++) {
            if (heroes.get(i).getHeroId().equalsIgnoreCase(updatedHero.getHeroId())) {
                heroes.set(i, updatedHero);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deleteHero(String heroId) {
        boolean removed = heroes.removeIf(hero -> hero.getHeroId().equalsIgnoreCase(clean(heroId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    public boolean addEquipment(Equipment item) {
        if (item == null || isBlank(item.getEquipmentId()) || findEquipmentById(item.getEquipmentId()) != null) {
            return false;
        }
        equipment.add(item);
        refreshIndexes();
        return true;
    }

    public boolean updateEquipment(Equipment updatedItem) {
        if (updatedItem == null || isBlank(updatedItem.getEquipmentId())) {
            return false;
        }
        for (int i = 0; i < equipment.size(); i++) {
            if (equipment.get(i).getEquipmentId().equalsIgnoreCase(updatedItem.getEquipmentId())) {
                equipment.set(i, updatedItem);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deleteEquipment(String equipmentId) {
        boolean removed = equipment.removeIf(item -> item.getEquipmentId().equalsIgnoreCase(clean(equipmentId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    public boolean addTeam(Team team) {
        if (team == null || isBlank(team.getTeamId()) || findTeamById(team.getTeamId()) != null) {
            return false;
        }
        teams.add(team);
        refreshIndexes();
        return true;
    }

    public boolean updateTeam(Team updatedTeam) {
        if (updatedTeam == null || isBlank(updatedTeam.getTeamId())) {
            return false;
        }
        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getTeamId().equalsIgnoreCase(updatedTeam.getTeamId())) {
                teams.set(i, updatedTeam);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deleteTeam(String teamId) {
        boolean removed = teams.removeIf(team -> team.getTeamId().equalsIgnoreCase(clean(teamId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    public boolean addMatchRecord(MatchRecord record) {
        if (record == null || isBlank(record.getMatchId()) || findMatchRecordById(record.getMatchId()) != null) {
            return false;
        }
        matchRecords.add(record);
        refreshIndexes();
        return true;
    }

    public boolean updateMatchRecord(MatchRecord updatedRecord) {
        if (updatedRecord == null || isBlank(updatedRecord.getMatchId())) {
            return false;
        }
        for (int i = 0; i < matchRecords.size(); i++) {
            if (matchRecords.get(i).getMatchId().equalsIgnoreCase(updatedRecord.getMatchId())) {
                matchRecords.set(i, updatedRecord);
                refreshIndexes();
                return true;
            }
        }
        return false;
    }

    public boolean deleteMatchRecord(String matchId) {
        boolean removed = matchRecords.removeIf(record -> record.getMatchId().equalsIgnoreCase(clean(matchId)));
        if (removed) {
            refreshIndexes();
        }
        return removed;
    }

    private static String key(String value) {
        return clean(value).toLowerCase();
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static boolean isBlank(String value) {
        return clean(value).isEmpty();
    }

    private static <T> List<T> safeCopy(List<T> source) {
        if (source == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(source);
    }
}
