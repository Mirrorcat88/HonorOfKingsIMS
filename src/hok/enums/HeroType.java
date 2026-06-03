package hok.enums;

public enum HeroType {
    TANK("Tank"),
    WARRIOR("Warrior"),
    MAGE("Mage"),
    ASSASSIN("Assassin"),
    MARKSMAN("Marksman"),
    SUPPORT("Support");

    private final String displayName;

    HeroType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
