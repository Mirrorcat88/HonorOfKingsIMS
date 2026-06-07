package hok.service;

import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SearchService {
    private GameDataManager dataManager;

    public SearchService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public String getPlayerLookupReport(String keyword) {
        Player player = findPlayer(keyword);
        if (player == null) {
            return "Player not found: " + safe(keyword);
        }

        StringBuilder report = new StringBuilder();
        Team team = dataManager.findTeamById(player.getTeamId());
        report.append("===== Player Lookup =====\n");
        report.append("ID: ").append(player.getId()).append("\n");
        report.append("Name: ").append(player.getName()).append("\n");
        report.append("Team: ").append(team == null ? player.getTeamId() : team.getName()).append("\n");
        report.append("Level: ").append(player.getLevel()).append("\n");
        report.append("Matches: ").append(player.getMatchCount()).append("\n");
        report.append("Wins: ").append(player.getWinCount()).append("\n");
        report.append(String.format("Win Rate: %.2f%%\n", player.getWinRate()));
        report.append("Owned Heroes:\n");

        if (player.getOwnedHeroIds().isEmpty()) {
            report.append("- None\n");
        } else {
            for (String heroId : player.getOwnedHeroIds()) {
                Hero hero = dataManager.findHeroById(heroId);
                if (hero == null) {
                    report.append("- Unknown hero ID: ").append(heroId).append("\n");
                } else {
                    report.append("- ").append(hero.getName())
                            .append(" (").append(hero.getHeroType().getDisplayName()).append(")");
                    report.append(" | Compatible Equipment: ")
                            .append(getEquipmentNames(hero.getCompatibleEquipmentIds())).append("\n");
                }
            }
        }
        return report.toString();
    }

    public String getTeamOverviewReport(String keyword) {
        Team team = findTeam(keyword);
        if (team == null) {
            return "Team not found: " + safe(keyword);
        }

        List<Player> members = getTeamMembers(team);
        int totalLevel = 0;
        Player topPlayer = null;
        for (Player player : members) {
            totalLevel += player.getLevel();
            if (topPlayer == null || comparePlayersForTop(player, topPlayer) < 0) {
                topPlayer = player;
            }
        }

        int totalMatches = 0;
        int wins = 0;
        for (MatchRecord record : dataManager.getAllMatchRecords()) {
            if (record.involvesTeam(team.getTeamId())) {
                totalMatches++;
                if (team.getTeamId().equalsIgnoreCase(record.getWinningTeamId())) {
                    wins++;
                }
            }
        }

        double averageLevel = members.isEmpty() ? 0.0 : totalLevel * 1.0 / members.size();
        double winRate = totalMatches == 0 ? 0.0 : wins * 100.0 / totalMatches;

        StringBuilder report = new StringBuilder();
        report.append("===== Team Overview =====\n");
        report.append("ID: ").append(team.getTeamId()).append("\n");
        report.append("Name: ").append(team.getName()).append("\n");
        report.append("Region: ").append(team.getRegion()).append("\n");
        report.append(String.format("Average Level: %.2f\n", averageLevel));
        report.append("Total Matches: ").append(totalMatches).append("\n");
        report.append("Wins: ").append(wins).append("\n");
        report.append(String.format("Win Rate: %.2f%%\n", winRate));
        report.append("Top Player: ").append(topPlayer == null ? "None" : topPlayer.getName()).append("\n");
        report.append("Members:\n");
        if (members.isEmpty()) {
            report.append("- None\n");
        } else {
            for (Player player : members) {
                report.append(String.format("- %s (%s), Level %d, Win Rate %.2f%%\n",
                        player.getName(), player.getId(), player.getLevel(), player.getWinRate()));
            }
        }
        return report.toString();
    }

    public String getHeroDetailsReport(String heroName) {
        Hero hero = findHero(heroName);
        if (hero == null) {
            return "Hero not found: " + safe(heroName);
        }

        StringBuilder report = new StringBuilder();
        report.append("===== Hero Details =====\n");
        report.append("ID: ").append(hero.getHeroId()).append("\n");
        report.append("Name: ").append(hero.getName()).append("\n");
        report.append("Type: ").append(hero.getHeroType().getDisplayName()).append("\n");
        report.append("Difficulty: ").append(hero.getDifficulty()).append("\n");
        report.append("Attack: ").append(hero.getAttack()).append("\n");
        report.append("Defense: ").append(hero.getDefense()).append("\n");
        report.append("Health: ").append(hero.getHealth()).append("\n");
        report.append("Compatible Equipment: ").append(getEquipmentNames(hero.getCompatibleEquipmentIds())).append("\n");
        appendRecommendedEquipment(report, hero);
        report.append("Players Who Own This Hero:\n");

        List<Player> owners = new ArrayList<>();
        for (Player player : dataManager.getAllPlayers()) {
            if (player.ownsHero(hero.getHeroId())) {
                owners.add(player);
            }
        }
        owners.sort(Comparator.comparing(Player::getName));
        if (owners.isEmpty()) {
            report.append("- None\n");
        } else {
            for (Player player : owners) {
                Team team = dataManager.findTeamById(player.getTeamId());
                report.append("- ").append(player.getName())
                        .append(" (").append(player.getId()).append(", ")
                        .append(team == null ? player.getTeamId() : team.getName())
                        .append(")\n");
            }
        }
        return report.toString();
    }

    private void appendRecommendedEquipment(StringBuilder report, Hero hero) {
        List<EquipmentScore> recommendations = new ArrayList<>();
        int maxUsage = getMaxEquipmentUsage();
        for (Equipment item : dataManager.getAllEquipment()) {
            double compatibilityScore = hero.isCompatibleWith(item.getEquipmentId()) ? 1.0 : 0.0;
            double normalizedRating = item.getAverageRating() / 5.0;
            double normalizedUsage = maxUsage == 0 ? 0.0 : item.getUsageCount() * 1.0 / maxUsage;
            double score = compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2;
            recommendations.add(new EquipmentScore(item, score));
        }
        recommendations.sort(Comparator.comparingDouble(EquipmentScore::getScore).reversed());

        report.append("Recommended Equipment:\n");
        int limit = Math.min(5, recommendations.size());
        for (int i = 0; i < limit; i++) {
            EquipmentScore recommendation = recommendations.get(i);
            Equipment item = recommendation.getEquipment();
            report.append(String.format("- %s (Score %.3f, Type %s)\n",
                    item.getName(), recommendation.getScore(), item.getEquipmentType().getDisplayName()));
        }
        report.append("Recommendation Formula: compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2\n");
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

    private Hero findHero(String keyword) {
        String cleaned = safe(keyword);
        Hero hero = dataManager.findHeroByName(cleaned);
        if (hero != null) {
            return hero;
        }
        return dataManager.findHeroById(cleaned);
    }

    private List<Player> getTeamMembers(Team team) {
        List<Player> members = new ArrayList<>();
        for (String playerId : team.getPlayerIds()) {
            Player player = dataManager.findPlayerById(playerId);
            if (player != null) {
                members.add(player);
            }
        }
        return members;
    }

    private int comparePlayersForTop(Player first, Player second) {
        int byWinRate = Double.compare(second.getWinRate(), first.getWinRate());
        if (byWinRate != 0) {
            return byWinRate;
        }
        int byLevel = Integer.compare(second.getLevel(), first.getLevel());
        if (byLevel != 0) {
            return byLevel;
        }
        return first.getName().compareToIgnoreCase(second.getName());
    }

    private String getEquipmentNames(List<String> equipmentIds) {
        List<String> names = new ArrayList<>();
        for (String equipmentId : equipmentIds) {
            Equipment item = dataManager.findEquipmentById(equipmentId);
            names.add(item == null ? equipmentId : item.getName());
        }
        if (names.isEmpty()) {
            return "None";
        }
        return String.join(", ", names);
    }

    private int getMaxEquipmentUsage() {
        int maxUsage = 0;
        for (Equipment item : dataManager.getAllEquipment()) {
            if (item.getUsageCount() > maxUsage) {
                maxUsage = item.getUsageCount();
            }
        }
        return maxUsage;
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private static class EquipmentScore {
        private Equipment equipment;
        private double score;

        EquipmentScore(Equipment equipment, double score) {
            this.equipment = equipment;
            this.score = score;
        }

        Equipment getEquipment() {
            return equipment;
        }

        double getScore() {
            return score;
        }
    }
}
