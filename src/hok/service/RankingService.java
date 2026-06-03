package hok.service;

import hok.enums.MatchResult;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankingService {
    private GameDataManager dataManager;

    public RankingService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public String getEquipmentStatisticsReport() {
        List<Equipment> items = dataManager.getAllEquipment();
        items.sort((first, second) -> Double.compare(
                calculateEquipmentScore(second),
                calculateEquipmentScore(first)
        ));

        StringBuilder report = new StringBuilder();
        report.append("===== Equipment Statistics =====\n");
        report.append(String.format("%-3s %-22s %-8s %-8s %-12s %-8s\n",
                "No", "Name", "Usage", "Rating", "Hero Count", "Score"));

        int rank = 1;
        for (Equipment item : items) {
            int compatibleHeroCount = countCompatibleHeroes(item.getEquipmentId());
            report.append(String.format("%-3d %-22s %-8d %-8.2f %-12d %-8.2f\n",
                    rank,
                    item.getName(),
                    item.getUsageCount(),
                    item.getAverageRating(),
                    compatibleHeroCount,
                    calculateEquipmentScore(item)));
            rank++;
        }
        report.append("Formula: usageCount * 0.4 + averageRating * 0.4 + compatibleHeroCount * 0.2\n");
        return report.toString();
    }

    public String getMatchHistoryForPlayer(String playerIdOrName) {
        Player player = findPlayer(playerIdOrName);
        if (player == null) {
            return "Player not found: " + safe(playerIdOrName);
        }
        Team team = dataManager.findTeamById(player.getTeamId());
        if (team == null) {
            return "Player found, but team is missing: " + player.getTeamId();
        }
        return buildMatchHistoryReport("Player: " + player.getName() + " | Team: " + team.getName(), team.getTeamId());
    }

    public String getMatchHistoryForTeam(String teamIdOrName) {
        Team team = findTeam(teamIdOrName);
        if (team == null) {
            return "Team not found: " + safe(teamIdOrName);
        }
        return buildMatchHistoryReport("Team: " + team.getName(), team.getTeamId());
    }

    public String getLeaderboardReport() {
        StringBuilder report = new StringBuilder();
        report.append("===== Leaderboard =====\n");
        appendPlayerSection(report, "Top Players By Win Rate", Comparator
                .comparingDouble(Player::getWinRate).reversed()
                .thenComparing(Comparator.comparingInt(Player::getLevel).reversed())
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        appendPlayerSection(report, "Top Players By Level", Comparator
                .comparingInt(Player::getLevel).reversed()
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        appendPlayerSection(report, "Top Players By Match Count", Comparator
                .comparingInt(Player::getMatchCount).reversed()
                .thenComparing(Comparator.comparingInt(Player::getLevel).reversed())
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        appendPlayerSection(report, "Top Players By Custom Score", (first, second) -> {
            int byScore = Double.compare(calculatePlayerScore(second), calculatePlayerScore(first));
            if (byScore != 0) {
                return byScore;
            }
            int byLevel = Integer.compare(second.getLevel(), first.getLevel());
            if (byLevel != 0) {
                return byLevel;
            }
            return first.getName().compareToIgnoreCase(second.getName());
        });
        report.append("Custom score: winRate * 0.5 + level * 0.3 + matchCount * 0.2\n");
        report.append("Tie handling: main score, then level descending, then name ascending.\n");
        return report.toString();
    }

    private String buildMatchHistoryReport(String title, String focusTeamId) {
        List<MatchRecord> records = new ArrayList<>();
        for (MatchRecord record : dataManager.getAllMatchRecords()) {
            if (record.involvesTeam(focusTeamId)) {
                records.add(record);
            }
        }
        records.sort(Comparator.comparing(MatchRecord::getDate).reversed());

        StringBuilder report = new StringBuilder();
        report.append("===== Match History =====\n");
        report.append(title).append("\n");
        if (records.isEmpty()) {
            report.append("No matches found.\n");
            return report.toString();
        }

        int wins = 0;
        int losses = 0;
        int draws = 0;
        for (MatchRecord record : records) {
            String focusResult = getFocusResult(record, focusTeamId);
            if ("WIN".equals(focusResult)) {
                wins++;
            } else if ("LOSS".equals(focusResult)) {
                losses++;
            } else {
                draws++;
            }
            report.append(formatMatch(record, focusTeamId, focusResult)).append("\n");
        }
        report.append(String.format("Record: %dW-%dL-%dD\n", wins, losses, draws));
        return report.toString();
    }

    private String formatMatch(MatchRecord record, String focusTeamId, String focusResult) {
        Team teamA = dataManager.findTeamById(record.getTeamAId());
        Team teamB = dataManager.findTeamById(record.getTeamBId());
        String teamAName = teamA == null ? record.getTeamAId() : teamA.getName();
        String teamBName = teamB == null ? record.getTeamBId() : teamB.getName();
        String winner = "None";
        if (record.getWinningTeamId() != null && !record.getWinningTeamId().trim().isEmpty()) {
            Team winningTeam = dataManager.findTeamById(record.getWinningTeamId());
            winner = winningTeam == null ? record.getWinningTeamId() : winningTeam.getName();
        }

        return String.format(
                "%s | %s vs %s | Result: %s | Winner: %s | Focus: %s | Heroes: %s | MVP: %s",
                record.getDate(),
                teamAName,
                teamBName,
                record.getResult().getDisplayName(),
                winner,
                focusResult,
                getHeroNames(record.getHeroIds()),
                getPlayerName(record.getMvpPlayerId())
        );
    }

    private void appendPlayerSection(StringBuilder report, String title, Comparator<Player> comparator) {
        List<Player> players = dataManager.getAllPlayers();
        players.sort(comparator);
        report.append("\n").append(title).append("\n");
        report.append(String.format("%-3s %-14s %-7s %-8s %-8s %-8s\n",
                "No", "Player", "Level", "Matches", "WinRate", "Score"));

        int rank = 1;
        for (Player player : players) {
            report.append(String.format("%-3d %-14s %-7d %-8d %-8s %-8.2f\n",
                    rank,
                    player.getName(),
                    player.getLevel(),
                    player.getMatchCount(),
                    String.format("%.2f%%", player.getWinRate()),
                    calculatePlayerScore(player)));
            rank++;
        }
    }

    private double calculateEquipmentScore(Equipment item) {
        int compatibleHeroCount = countCompatibleHeroes(item.getEquipmentId());
        return item.getUsageCount() * 0.4 + item.getAverageRating() * 0.4 + compatibleHeroCount * 0.2;
    }

    private double calculatePlayerScore(Player player) {
        return player.getWinRate() * 0.5 + player.getLevel() * 0.3 + player.getMatchCount() * 0.2;
    }

    private int countCompatibleHeroes(String equipmentId) {
        int count = 0;
        for (Hero hero : dataManager.getAllHeroes()) {
            if (hero.isCompatibleWith(equipmentId)) {
                count++;
            }
        }
        return count;
    }

    private String getFocusResult(MatchRecord record, String focusTeamId) {
        if (record.getResult() == MatchResult.DRAW) {
            return "DRAW";
        }
        if (focusTeamId.equalsIgnoreCase(record.getWinningTeamId())) {
            return "WIN";
        }
        return "LOSS";
    }

    private Player findPlayer(String keyword) {
        String cleaned = safe(keyword);
        Player player = dataManager.findPlayerById(cleaned);
        if (player != null) {
            return player;
        }
        return dataManager.findPlayerByName(cleaned);
    }

    private Team findTeam(String keyword) {
        String cleaned = safe(keyword);
        Team team = dataManager.findTeamById(cleaned);
        if (team != null) {
            return team;
        }
        return dataManager.findTeamByName(cleaned);
    }

    private String getHeroNames(List<String> heroIds) {
        List<String> names = new ArrayList<>();
        for (String heroId : heroIds) {
            Hero hero = dataManager.findHeroById(heroId);
            names.add(hero == null ? heroId : hero.getName());
        }
        return names.isEmpty() ? "None" : String.join(", ", names);
    }

    private String getPlayerName(String playerId) {
        Player player = dataManager.findPlayerById(playerId);
        return player == null ? safe(playerId) : player.getName();
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}
