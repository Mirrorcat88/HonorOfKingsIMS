package hok.enums;

public enum EquipmentType {
    ATTACK("Attack"),
    MAGIC("Magic"),
    DEFENSE("Defense"),
    MOVEMENT("Movement"),
    JUNGLE("Jungle"),
    SUPPORT("Support");

    private final String displayName;

    EquipmentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
