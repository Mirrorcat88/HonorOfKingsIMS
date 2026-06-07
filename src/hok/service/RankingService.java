package hok.service;

import hok.enums.MatchResult;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public String getMatchHistoryForPlayer(String playerIdOrName, int lastN) {
        Player player = findPlayer(playerIdOrName);
        if (player == null) {
            return "Player not found: " + safe(playerIdOrName);
        }
        Team team = dataManager.findTeamById(player.getTeamId());
        if (team == null) {
            return "Player found, but team is missing: " + player.getTeamId();
        }
        return buildMatchHistoryReport("Player: " + player.getName() + " | Team: " + team.getName(),
                team.getTeamId(), player.getId(), lastN);
    }

    public String getMatchHistoryForTeam(String teamIdOrName, int lastN) {
        Team team = findTeam(teamIdOrName);
        if (team == null) {
            return "Team not found: " + safe(teamIdOrName);
        }
        return buildMatchHistoryReport("Team: " + team.getName(), team.getTeamId(), null, lastN);
    }

    public String getLeaderboardReport() {
        return getLeaderboardReport(dataManager.getAllPlayers().size());
    }

    public String getLeaderboardReport(int topX) {
        int limit = Math.max(1, Math.min(topX, dataManager.getAllPlayers().size()));
        StringBuilder report = new StringBuilder();
        report.append("===== Leaderboard =====\n");
        report.append("Top X: ").append(limit).append("\n");
        appendPlayerSection(report, "Top Players By Win Rate", Comparator
                .comparingDouble(Player::getWinRate).reversed()
                .thenComparing(Comparator.comparingInt(Player::getLevel).reversed())
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER), limit);
        appendPlayerSection(report, "Top Players By Level", Comparator
                .comparingInt(Player::getLevel).reversed()
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER), limit);
        appendPlayerSection(report, "Top Players By Match Count", Comparator
                .comparingInt(Player::getMatchCount).reversed()
                .thenComparing(Comparator.comparingInt(Player::getLevel).reversed())
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER), limit);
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
        }, limit);
        report.append("Custom score: winRate * 0.5 + level * 0.3 + matchCount * 0.2\n");
        report.append("Tie handling: main score, then level descending, then name ascending.\n");
        return report.toString();
    }

    private String buildMatchHistoryReport(String title, String focusTeamId, String focusPlayerId, int lastN) {
        List<MatchRecord> records = new ArrayList<>();
        for (MatchRecord record : dataManager.getAllMatchRecords()) {
            boolean matchesFocus = focusPlayerId == null
                    ? record.involvesTeam(focusTeamId)
                    : record.involvesPlayer(focusPlayerId);
            if (matchesFocus) {
                records.add(record);
            }
        }
        records.sort(Comparator.comparing(MatchRecord::getDate).reversed());

        StringBuilder report = new StringBuilder();
        report.append("===== Match History =====\n");
        report.append(title).append("\n");
        report.append("Requested Last N: ").append(lastN).append("\n");
        if (records.isEmpty()) {
            report.append("No matches found.\n");
            return report.toString();
        }

        List<MatchRecord> displayedRecords = records.subList(0, Math.min(lastN, records.size()));
        report.append("Displayed Matches: ").append(displayedRecords.size())
                .append(" of ").append(records.size()).append(" available\n");

        int wins = 0;
        int losses = 0;
        int draws = 0;
        for (MatchRecord record : displayedRecords) {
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
        appendHeroPickRateSummary(report, displayedRecords);
        return report.toString();
    }

    private void appendHeroPickRateSummary(StringBuilder report, List<MatchRecord> displayedRecords) {
        report.append("Hero Pick Rate Summary:\n");
        if (displayedRecords.isEmpty()) {
            report.append("- No displayed matches.\n");
            return;
        }

        Map<String, Integer> heroCounts = new HashMap<>();
        for (MatchRecord record : displayedRecords) {
            for (String heroId : record.getHeroIds()) {
                String cleanedHeroId = safe(heroId);
                if (!cleanedHeroId.isEmpty()) {
                    heroCounts.put(cleanedHeroId, heroCounts.getOrDefault(cleanedHeroId, 0) + 1);
                }
            }
        }

        List<String> heroIds = new ArrayList<>(heroCounts.keySet());
        heroIds.sort((first, second) -> {
            int byCount = Integer.compare(heroCounts.get(second), heroCounts.get(first));
            if (byCount != 0) {
                return byCount;
            }
            return getHeroName(first).compareToIgnoreCase(getHeroName(second));
        });

        for (String heroId : heroIds) {
            int appearances = heroCounts.get(heroId);
            double pickRate = appearances * 100.0 / displayedRecords.size();
            report.append(String.format("- %s: %d appearance(s), %.2f%%\n",
                    getHeroName(heroId), appearances, pickRate));
        }
        report.append("Hero pick rate formula: heroAppearancesInDisplayedMatches / displayedMatchCount * 100%\n");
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
                "%s | %s vs %s | Opponent: %s | Result: %s | Winner: %s | Focus: %s | Heroes: %s | Participants: %s | MVP: %s",
                record.getDate(),
                teamAName,
                teamBName,
                getOpponentName(record, focusTeamId),
                record.getResult().getDisplayName(),
                winner,
                focusResult,
                getHeroNames(record.getHeroIds()),
                getPlayerNames(record.getPlayerIds()),
                getPlayerName(record.getMvpPlayerId())
        );
    }

    private void appendPlayerSection(StringBuilder report, String title, Comparator<Player> comparator, int limit) {
        List<Player> players = dataManager.getAllPlayers();
        players.sort(comparator);
        report.append("\n").append(title).append("\n");
        report.append(String.format("%-3s %-14s %-7s %-8s %-8s %-8s\n",
                "No", "Player", "Level", "Matches", "WinRate", "Score"));

        int rank = 1;
        for (int i = 0; i < Math.min(limit, players.size()); i++) {
            Player player = players.get(i);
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
            names.add(getHeroName(heroId));
        }
        return names.isEmpty() ? "None" : String.join(", ", names);
    }

    private String getPlayerNames(List<String> playerIds) {
        List<String> names = new ArrayList<>();
        for (String playerId : playerIds) {
            String name = getPlayerName(playerId);
            if (!name.isEmpty()) {
                names.add(name);
            }
        }
        return names.isEmpty() ? "None" : String.join(", ", names);
    }

    private String getOpponentName(MatchRecord record, String focusTeamId) {
        if (focusTeamId == null || focusTeamId.trim().isEmpty()) {
            return "Unknown";
        }
        String opponentTeamId;
        if (focusTeamId.equalsIgnoreCase(record.getTeamAId())) {
            opponentTeamId = record.getTeamBId();
        } else if (focusTeamId.equalsIgnoreCase(record.getTeamBId())) {
            opponentTeamId = record.getTeamAId();
        } else {
            return "Unknown";
        }
        Team opponent = dataManager.findTeamById(opponentTeamId);
        return opponent == null ? opponentTeamId : opponent.getName();
    }

    private String getHeroName(String heroId) {
        Hero hero = dataManager.findHeroById(heroId);
        return hero == null ? safe(heroId) : hero.getName();
    }

    private String getPlayerName(String playerId) {
        Player player = dataManager.findPlayerById(playerId);
        return player == null ? safe(playerId) : player.getName();
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}
