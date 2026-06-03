package hok.enums;

public enum Role {
    ADMIN("Admin"),
    PLAYER("Player");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
