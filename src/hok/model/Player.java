package hok.model;

import hok.enums.Role;
import hok.interfacepkg.Reportable;

import java.util.ArrayList;
import java.util.List;

public class Player extends Person implements Reportable {
    private int level;
    private String teamId;
    private List<String> ownedHeroIds;
    private int matchCount;
    private int winCount;

    public Player(String id, String name, String username, String password, int level, String teamId,
                  List<String> ownedHeroIds, int matchCount, int winCount) {
        super(id, name, username, password, Role.PLAYER);
        this.level = level;
        this.teamId = teamId;
        this.ownedHeroIds = new ArrayList<>();
        setOwnedHeroIds(ownedHeroIds);
        setMatchCount(matchCount);
        setWinCount(winCount);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public List<String> getOwnedHeroIds() {
        return new ArrayList<>(ownedHeroIds);
    }

    public void setOwnedHeroIds(List<String> ownedHeroIds) {
        this.ownedHeroIds.clear();
        if (ownedHeroIds == null) {
            return;
        }
        for (String heroId : ownedHeroIds) {
            addHero(heroId);
        }
    }

    public int getMatchCount() {
        return matchCount;
    }

    public void setMatchCount(int matchCount) {
        this.matchCount = Math.max(0, matchCount);
        if (winCount > this.matchCount) {
            winCount = this.matchCount;
        }
    }

    public int getWinCount() {
        return winCount;
    }

    public void setWinCount(int winCount) {
        this.winCount = Math.max(0, winCount);
        if (this.winCount > matchCount) {
            this.winCount = matchCount;
        }
    }

    public double getWinRate() {
        if (matchCount == 0) {
            return 0.0;
        }
        return winCount * 100.0 / matchCount;
    }

    public void addHero(String heroId) {
        if (heroId == null) {
            return;
        }
        String cleanedHeroId = heroId.trim();
        if (!cleanedHeroId.isEmpty() && !ownedHeroIds.contains(cleanedHeroId)) {
            ownedHeroIds.add(cleanedHeroId);
        }
    }

    public boolean removeHero(String heroId) {
        if (heroId == null) {
            return false;
        }
        return ownedHeroIds.remove(heroId.trim());
    }

    public boolean ownsHero(String heroId) {
        if (heroId == null) {
            return false;
        }
        return ownedHeroIds.contains(heroId.trim());
    }

    public void recordMatch(boolean won) {
        matchCount++;
        if (won) {
            winCount++;
        }
    }

    @Override
    public String getReport() {
        return String.format(
                "Player[id=%s, name=%s, level=%d, teamId=%s, winRate=%.2f%%, heroes=%s]",
                getId(), getName(), level, teamId, getWinRate(), String.join("|", ownedHeroIds)
        );
    }
}
