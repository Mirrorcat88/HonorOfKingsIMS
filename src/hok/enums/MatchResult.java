package hok.enums;

public enum MatchResult {
    TEAM_A_WIN("Team A Win"),
    TEAM_B_WIN("Team B Win"),
    DRAW("Draw");

    private final String displayName;

    MatchResult(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
