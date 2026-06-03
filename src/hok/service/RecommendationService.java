package hok.service;

import hok.model.Equipment;
import hok.model.Hero;
import hok.model.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RecommendationService {
    private GameDataManager dataManager;

    public RecommendationService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public String recommendEquipmentForHero(String heroNameOrId) {
        Hero hero = findHero(heroNameOrId);
        if (hero == null) {
            return "Hero not found: " + safe(heroNameOrId);
        }

        List<EquipmentRecommendation> recommendations = new ArrayList<>();
        for (Equipment item : dataManager.getAllEquipment()) {
            double compatibilityScore = hero.isCompatibleWith(item.getEquipmentId()) ? 1.0 : 0.0;
            double score = calculateScore(compatibilityScore, item);
            recommendations.add(new EquipmentRecommendation(item, score, compatibilityScore));
        }
        recommendations.sort(Comparator.comparingDouble(EquipmentRecommendation::getScore).reversed());

        StringBuilder report = new StringBuilder();
        report.append("===== Equipment Recommendation For Hero =====\n");
        report.append("Hero: ").append(hero.getName()).append(" (").append(hero.getHeroType().getDisplayName()).append(")\n");
        appendRecommendationRows(report, recommendations, 5);
        report.append("Formula: compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2\n");
        return report.toString();
    }

    public String recommendEquipmentForPlayer(String playerIdOrName) {
        Player player = findPlayer(playerIdOrName);
        if (player == null) {
            return "Player not found: " + safe(playerIdOrName);
        }
        if (player.getOwnedHeroIds().isEmpty()) {
            return "Player has no owned heroes, so equipment cannot be recommended.";
        }

        List<EquipmentRecommendation> recommendations = new ArrayList<>();
        for (Equipment item : dataManager.getAllEquipment()) {
            double compatibilityScore = calculatePlayerCompatibilityScore(player, item);
            double score = calculateScore(compatibilityScore, item);
            recommendations.add(new EquipmentRecommendation(item, score, compatibilityScore));
        }
        recommendations.sort(Comparator.comparingDouble(EquipmentRecommendation::getScore).reversed());

        StringBuilder report = new StringBuilder();
        report.append("===== Equipment Recommendation For Player =====\n");
        report.append("Player: ").append(player.getName()).append("\n");
        report.append("Owned Heroes: ").append(getHeroNames(player.getOwnedHeroIds())).append("\n");
        appendRecommendationRows(report, recommendations, 5);
        report.append("Formula: compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2\n");
        return report.toString();
    }

    private void appendRecommendationRows(StringBuilder report, List<EquipmentRecommendation> recommendations, int limit) {
        report.append(String.format("%-3s %-22s %-10s %-8s %-8s %-8s\n",
                "No", "Equipment", "Compat", "Rating", "Usage", "Score"));
        int count = Math.min(limit, recommendations.size());
        for (int i = 0; i < count; i++) {
            EquipmentRecommendation recommendation = recommendations.get(i);
            Equipment item = recommendation.getEquipment();
            report.append(String.format("%-3d %-22s %-10.2f %-8.2f %-8d %-8.3f\n",
                    i + 1,
                    item.getName(),
                    recommendation.getCompatibilityScore(),
                    item.getAverageRating(),
                    item.getUsageCount(),
                    recommendation.getScore()));
        }
    }

    private double calculateScore(double compatibilityScore, Equipment item) {
        double normalizedRating = item.getAverageRating() / 5.0;
        double normalizedUsage = getMaxUsageCount() == 0 ? 0.0 : item.getUsageCount() * 1.0 / getMaxUsageCount();
        return compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2;
    }

    private double calculatePlayerCompatibilityScore(Player player, Equipment item) {
        int compatibleCount = 0;
        for (String heroId : player.getOwnedHeroIds()) {
            Hero hero = dataManager.findHeroById(heroId);
            if (hero != null && hero.isCompatibleWith(item.getEquipmentId())) {
                compatibleCount++;
            }
        }
        return compatibleCount * 1.0 / player.getOwnedHeroIds().size();
    }

    private int getMaxUsageCount() {
        int max = 0;
        for (Equipment item : dataManager.getAllEquipment()) {
            if (item.getUsageCount() > max) {
                max = item.getUsageCount();
            }
        }
        return max;
    }

    private Hero findHero(String keyword) {
        String cleaned = safe(keyword);
        Hero hero = dataManager.findHeroByName(cleaned);
        if (hero != null) {
            return hero;
        }
        return dataManager.findHeroById(cleaned);
    }

    private Player findPlayer(String keyword) {
        String cleaned = safe(keyword);
        Player player = dataManager.findPlayerById(cleaned);
        if (player != null) {
            return player;
        }
        return dataManager.findPlayerByName(cleaned);
    }

    private String getHeroNames(List<String> heroIds) {
        List<String> names = new ArrayList<>();
        for (String heroId : heroIds) {
            Hero hero = dataManager.findHeroById(heroId);
            names.add(hero == null ? heroId : hero.getName());
        }
        return String.join(", ", names);
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private static class EquipmentRecommendation {
        private Equipment equipment;
        private double score;
        private double compatibilityScore;

        EquipmentRecommendation(Equipment equipment, double score, double compatibilityScore) {
            this.equipment = equipment;
            this.score = score;
            this.compatibilityScore = compatibilityScore;
        }

        Equipment getEquipment() {
            return equipment;
        }

        double getScore() {
            return score;
        }

        double getCompatibilityScore() {
            return compatibilityScore;
        }
    }
}
