package hok.model;

import hok.interfacepkg.Reportable;

import java.util.ArrayList;
import java.util.List;

public class Team implements Reportable {
    private String teamId;
    private String name;
    private String region;
    private List<String> playerIds;

    public Team(String teamId, String name, String region, List<String> playerIds) {
        this.teamId = teamId;
        this.name = name;
        this.region = region;
        this.playerIds = new ArrayList<>();
        setPlayerIds(playerIds);
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public List<String> getPlayerIds() {
        return new ArrayList<>(playerIds);
    }

    public void setPlayerIds(List<String> playerIds) {
        this.playerIds.clear();
        if (playerIds == null) {
            return;
        }
        for (String playerId : playerIds) {
            addPlayer(playerId);
        }
    }

    public void addPlayer(String playerId) {
        if (playerId == null) {
            return;
        }
        String cleanedPlayerId = playerId.trim();
        if (!cleanedPlayerId.isEmpty() && !playerIds.contains(cleanedPlayerId)) {
            playerIds.add(cleanedPlayerId);
        }
    }

    public boolean removePlayer(String playerId) {
        if (playerId == null) {
            return false;
        }
        return playerIds.remove(playerId.trim());
    }

    public boolean hasPlayer(String playerId) {
        if (playerId == null) {
            return false;
        }
        return playerIds.contains(playerId.trim());
    }

    @Override
    public String getReport() {
        return String.format(
                "Team[id=%s, name=%s, region=%s, members=%d, playerIds=%s]",
                teamId, name, region, playerIds.size(), String.join("|", playerIds)
        );
    }
}
