package hok.storage;

import hok.enums.EquipmentType;
import hok.enums.HeroType;
import hok.enums.MatchResult;
import hok.model.Admin;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;
import hok.service.GameDataManager;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileStorageService {
    private Path dataFolderPath;
    private String lastMessage;
    private int skippedRows;

    public FileStorageService(String dataFolderPath) {
        this.dataFolderPath = Paths.get(dataFolderPath);
        this.lastMessage = "";
    }

    public boolean saveAll(GameDataManager dataManager) {
        try {
            Files.createDirectories(dataFolderPath);
            savePlayers(dataManager.getAllPlayers());
            saveAdmins(dataManager.getAllAdmins());
            saveHeroes(dataManager.getAllHeroes());
            saveEquipment(dataManager.getAllEquipment());
            saveTeams(dataManager.getAllTeams());
            saveMatches(dataManager.getAllMatchRecords());
            lastMessage = "Data saved successfully to " + dataFolderPath.toString();
            return true;
        } catch (IOException e) {
            lastMessage = "Save failed: " + e.getMessage();
            return false;
        }
    }

    public boolean loadAll(GameDataManager dataManager) {
        StringBuilder message = new StringBuilder();
        skippedRows = 0;
        boolean success = true;

        try {
            if (exists("players.csv")) {
                dataManager.setPlayers(loadPlayers());
                message.append("Loaded players.csv\n");
            } else {
                message.append("Missing players.csv. Existing player data kept.\n");
            }

            if (exists("admins.csv")) {
                dataManager.setAdmins(loadAdmins());
                message.append("Loaded admins.csv\n");
            } else {
                message.append("Missing admins.csv. Existing admin data kept.\n");
            }

            if (exists("heroes.csv")) {
                dataManager.setHeroes(loadHeroes());
                message.append("Loaded heroes.csv\n");
            } else {
                message.append("Missing heroes.csv. Existing hero data kept.\n");
            }

            if (exists("equipment.csv")) {
                dataManager.setEquipment(loadEquipment());
                message.append("Loaded equipment.csv\n");
            } else {
                message.append("Missing equipment.csv. Existing equipment data kept.\n");
            }

            if (exists("teams.csv")) {
                dataManager.setTeams(loadTeams());
                message.append("Loaded teams.csv\n");
            } else {
                message.append("Missing teams.csv. Existing team data kept.\n");
            }

            if (exists("matches.csv")) {
                dataManager.setMatchRecords(loadMatches());
                message.append("Loaded matches.csv\n");
            } else {
                message.append("Missing matches.csv. Existing match data kept.\n");
            }
            dataManager.refreshIndexes();
        } catch (IOException e) {
            success = false;
            message.append("Load failed: ").append(e.getMessage()).append("\n");
        }

        if (skippedRows > 0) {
            message.append("Skipped invalid rows: ").append(skippedRows).append("\n");
        }
        lastMessage = message.toString().trim();
        return success;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    private void savePlayers(List<Player> players) throws IOException {
        try (BufferedWriter writer = writer("players.csv")) {
            writer.write("id,name,username,password,level,teamId,ownedHeroIds,matchCount,winCount");
            writer.newLine();
            for (Player player : players) {
                writer.write(String.join(",",
                        clean(player.getId()),
                        clean(player.getName()),
                        clean(player.getUsername()),
                        clean(player.getPassword()),
                        String.valueOf(player.getLevel()),
                        clean(player.getTeamId()),
                        joinIds(player.getOwnedHeroIds()),
                        String.valueOf(player.getMatchCount()),
                        String.valueOf(player.getWinCount())));
                writer.newLine();
            }
        }
    }

    private void saveAdmins(List<Admin> admins) throws IOException {
        try (BufferedWriter writer = writer("admins.csv")) {
            writer.write("id,name,username,password,permissionLevel");
            writer.newLine();
            for (Admin admin : admins) {
                writer.write(String.join(",",
                        clean(admin.getId()),
                        clean(admin.getName()),
                        clean(admin.getUsername()),
                        clean(admin.getPassword()),
                        String.valueOf(admin.getPermissionLevel())));
                writer.newLine();
            }
        }
    }

    private void saveHeroes(List<Hero> heroes) throws IOException {
        try (BufferedWriter writer = writer("heroes.csv")) {
            writer.write("heroId,name,heroType,difficulty,attack,defense,health,compatibleEquipmentIds");
            writer.newLine();
            for (Hero hero : heroes) {
                writer.write(String.join(",",
                        clean(hero.getHeroId()),
                        clean(hero.getName()),
                        hero.getHeroType().name(),
                        String.valueOf(hero.getDifficulty()),
                        String.valueOf(hero.getAttack()),
                        String.valueOf(hero.getDefense()),
                        String.valueOf(hero.getHealth()),
                        joinIds(hero.getCompatibleEquipmentIds())));
                writer.newLine();
            }
        }
    }

    private void saveEquipment(List<Equipment> equipment) throws IOException {
        try (BufferedWriter writer = writer("equipment.csv")) {
            writer.write("equipmentId,name,equipmentType,price,usageCount,averageRating,description");
            writer.newLine();
            for (Equipment item : equipment) {
                writer.write(String.join(",",
                        clean(item.getEquipmentId()),
                        clean(item.getName()),
                        item.getEquipmentType().name(),
                        String.valueOf(item.getPrice()),
                        String.valueOf(item.getUsageCount()),
                        String.valueOf(item.getAverageRating()),
                        clean(item.getDescription())));
                writer.newLine();
            }
        }
    }

    private void saveTeams(List<Team> teams) throws IOException {
        try (BufferedWriter writer = writer("teams.csv")) {
            writer.write("teamId,name,region,playerIds");
            writer.newLine();
            for (Team team : teams) {
                writer.write(String.join(",",
                        clean(team.getTeamId()),
                        clean(team.getName()),
                        clean(team.getRegion()),
                        joinIds(team.getPlayerIds())));
                writer.newLine();
            }
        }
    }

    private void saveMatches(List<MatchRecord> matches) throws IOException {
        try (BufferedWriter writer = writer("matches.csv")) {
            writer.write("matchId,date,teamAId,teamBId,winningTeamId,result,heroIds,playerIds,mvpPlayerId,notes");
            writer.newLine();
            for (MatchRecord record : matches) {
                writer.write(String.join(",",
                        clean(record.getMatchId()),
                        clean(record.getDate()),
                        clean(record.getTeamAId()),
                        clean(record.getTeamBId()),
                        clean(record.getWinningTeamId()),
                        record.getResult().name(),
                        joinIds(record.getHeroIds()),
                        joinIds(record.getPlayerIds()),
                        clean(record.getMvpPlayerId()),
                        clean(record.getNotes())));
                writer.newLine();
            }
        }
    }

    private List<Player> loadPlayers() throws IOException {
        List<Player> players = new ArrayList<>();
        for (String line : dataLines("players.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 9) {
                    skippedRows++;
                    continue;
                }
                players.add(new Player(parts[0], parts[1], parts[2], parts[3],
                        Integer.parseInt(parts[4]), parts[5], splitIds(parts[6]),
                        Integer.parseInt(parts[7]), Integer.parseInt(parts[8])));
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return players;
    }

    private List<Admin> loadAdmins() throws IOException {
        List<Admin> admins = new ArrayList<>();
        for (String line : dataLines("admins.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 5) {
                    skippedRows++;
                    continue;
                }
                admins.add(new Admin(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return admins;
    }

    private List<Hero> loadHeroes() throws IOException {
        List<Hero> heroes = new ArrayList<>();
        for (String line : dataLines("heroes.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 8) {
                    skippedRows++;
                    continue;
                }
                heroes.add(new Hero(parts[0], parts[1], HeroType.valueOf(parts[2]),
                        Integer.parseInt(parts[3]), Integer.parseInt(parts[4]),
                        Integer.parseInt(parts[5]), Integer.parseInt(parts[6]), splitIds(parts[7])));
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return heroes;
    }

    private List<Equipment> loadEquipment() throws IOException {
        List<Equipment> equipment = new ArrayList<>();
        for (String line : dataLines("equipment.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 7) {
                    skippedRows++;
                    continue;
                }
                equipment.add(new Equipment(parts[0], parts[1], EquipmentType.valueOf(parts[2]),
                        Integer.parseInt(parts[3]), Integer.parseInt(parts[4]),
                        Double.parseDouble(parts[5]), parts[6]));
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return equipment;
    }

    private List<Team> loadTeams() throws IOException {
        List<Team> teams = new ArrayList<>();
        for (String line : dataLines("teams.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 4) {
                    skippedRows++;
                    continue;
                }
                teams.add(new Team(parts[0], parts[1], parts[2], splitIds(parts[3])));
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return teams;
    }

    private List<MatchRecord> loadMatches() throws IOException {
        List<MatchRecord> matches = new ArrayList<>();
        for (String line : dataLines("matches.csv")) {
            try {
                String[] parts = split(line);
                if (parts.length < 9) {
                    skippedRows++;
                    continue;
                }
                if (parts.length >= 10) {
                    matches.add(new MatchRecord(parts[0], parts[1], parts[2], parts[3], parts[4],
                            MatchResult.valueOf(parts[5]), splitIds(parts[6]), splitIds(parts[7]), parts[8], parts[9]));
                } else {
                    matches.add(new MatchRecord(parts[0], parts[1], parts[2], parts[3], parts[4],
                            MatchResult.valueOf(parts[5]), splitIds(parts[6]), parts[7], parts[8]));
                }
            } catch (RuntimeException e) {
                skippedRows++;
            }
        }
        return matches;
    }

    private BufferedWriter writer(String fileName) throws IOException {
        return Files.newBufferedWriter(dataFolderPath.resolve(fileName), StandardCharsets.UTF_8);
    }

    private List<String> dataLines(String fileName) throws IOException {
        List<String> lines = Files.readAllLines(dataFolderPath.resolve(fileName), StandardCharsets.UTF_8);
        if (lines.size() <= 1) {
            return new ArrayList<>();
        }
        return lines.subList(1, lines.size());
    }

    private boolean exists(String fileName) {
        return Files.exists(dataFolderPath.resolve(fileName));
    }

    private String[] split(String line) {
        return line.split(",", -1);
    }

    private String clean(String value) {
        if (value == null) {
            return "";
        }
        return value.replace(",", " ").replace("\r", " ").replace("\n", " ").trim();
    }

    private String joinIds(List<String> ids) {
        List<String> cleaned = new ArrayList<>();
        for (String id : ids) {
            cleaned.add(clean(id));
        }
        return String.join("|", cleaned);
    }

    private List<String> splitIds(String rawValue) {
        List<String> ids = new ArrayList<>();
        if (rawValue == null || rawValue.trim().isEmpty()) {
            return ids;
        }
        String[] parts = rawValue.split("\\|");
        for (String part : parts) {
            String cleaned = part.trim();
            if (!cleaned.isEmpty()) {
                ids.add(cleaned);
            }
        }
        return ids;
    }
}
