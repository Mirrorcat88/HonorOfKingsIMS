package hok.model;

import hok.enums.HeroType;
import hok.interfacepkg.Reportable;

import java.util.ArrayList;
import java.util.List;

public class Hero implements Reportable {
    private String heroId;
    private String name;
    private HeroType heroType;
    private int difficulty;
    private int attack;
    private int defense;
    private int health;
    private List<String> compatibleEquipmentIds;

    public Hero(String heroId, String name, HeroType heroType, int difficulty, int attack, int defense,
                int health, List<String> compatibleEquipmentIds) {
        this.heroId = heroId;
        this.name = name;
        this.heroType = heroType;
        this.difficulty = difficulty;
        this.attack = attack;
        this.defense = defense;
        this.health = health;
        this.compatibleEquipmentIds = new ArrayList<>();
        setCompatibleEquipmentIds(compatibleEquipmentIds);
    }

    public String getHeroId() {
        return heroId;
    }

    public void setHeroId(String heroId) {
        this.heroId = heroId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public HeroType getHeroType() {
        return heroType;
    }

    public void setHeroType(HeroType heroType) {
        this.heroType = heroType;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public List<String> getCompatibleEquipmentIds() {
        return new ArrayList<>(compatibleEquipmentIds);
    }

    public void setCompatibleEquipmentIds(List<String> compatibleEquipmentIds) {
        this.compatibleEquipmentIds.clear();
        if (compatibleEquipmentIds == null) {
            return;
        }
        for (String equipmentId : compatibleEquipmentIds) {
            addCompatibleEquipment(equipmentId);
        }
    }

    public void addCompatibleEquipment(String equipmentId) {
        if (equipmentId == null) {
            return;
        }
        String cleanedEquipmentId = equipmentId.trim();
        if (!cleanedEquipmentId.isEmpty() && !compatibleEquipmentIds.contains(cleanedEquipmentId)) {
            compatibleEquipmentIds.add(cleanedEquipmentId);
        }
    }

    public boolean removeCompatibleEquipment(String equipmentId) {
        if (equipmentId == null) {
            return false;
        }
        return compatibleEquipmentIds.remove(equipmentId.trim());
    }

    public boolean isCompatibleWith(String equipmentId) {
        if (equipmentId == null) {
            return false;
        }
        return compatibleEquipmentIds.contains(equipmentId.trim());
    }

    @Override
    public String getReport() {
        return String.format(
                "Hero[id=%s, name=%s, type=%s, difficulty=%d, attack=%d, defense=%d, health=%d, compatibleEquipment=%s]",
                heroId, name, heroType.getDisplayName(), difficulty, attack, defense, health,
                String.join("|", compatibleEquipmentIds)
        );
    }
}
