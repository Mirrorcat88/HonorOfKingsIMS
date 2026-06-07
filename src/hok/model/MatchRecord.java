package hok.model;

import hok.enums.MatchResult;
import hok.interfacepkg.Reportable;

import java.util.ArrayList;
import java.util.List;

public class MatchRecord implements Reportable {
    private String matchId;
    private String date;
    private String teamAId;
    private String teamBId;
    private String winningTeamId;
    private MatchResult result;
    private List<String> heroIds;
    private List<String> playerIds;
    private String mvpPlayerId;
    private String notes;

    public MatchRecord(String matchId, String date, String teamAId, String teamBId, String winningTeamId,
                       MatchResult result, List<String> heroIds, String mvpPlayerId, String notes) {
        this(matchId, date, teamAId, teamBId, winningTeamId, result, heroIds, new ArrayList<>(), mvpPlayerId, notes);
    }

    public MatchRecord(String matchId, String date, String teamAId, String teamBId, String winningTeamId,
                       MatchResult result, List<String> heroIds, List<String> playerIds,
                       String mvpPlayerId, String notes) {
        this.matchId = matchId;
        this.date = date;
        this.teamAId = teamAId;
        this.teamBId = teamBId;
        this.winningTeamId = winningTeamId;
        this.result = result;
        this.heroIds = new ArrayList<>();
        setHeroIds(heroIds);
        this.playerIds = new ArrayList<>();
        setPlayerIds(playerIds);
        this.mvpPlayerId = mvpPlayerId;
        this.notes = notes;
    }

    public String getMatchId() {
        return matchId;
    }

    public void setMatchId(String matchId) {
        this.matchId = matchId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTeamAId() {
        return teamAId;
    }

    public void setTeamAId(String teamAId) {
        this.teamAId = teamAId;
    }

    public String getTeamBId() {
        return teamBId;
    }

    public void setTeamBId(String teamBId) {
        this.teamBId = teamBId;
    }

    public String getWinningTeamId() {
        return winningTeamId;
    }

    public void setWinningTeamId(String winningTeamId) {
        this.winningTeamId = winningTeamId;
    }

    public MatchResult getResult() {
        return result;
    }

    public void setResult(MatchResult result) {
        this.result = result;
    }

    public List<String> getHeroIds() {
        return new ArrayList<>(heroIds);
    }

    public void setHeroIds(List<String> heroIds) {
        this.heroIds.clear();
        if (heroIds == null) {
            return;
        }
        for (String heroId : heroIds) {
            addHero(heroId);
        }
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

    public String getMvpPlayerId() {
        return mvpPlayerId;
    }

    public void setMvpPlayerId(String mvpPlayerId) {
        this.mvpPlayerId = mvpPlayerId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void addHero(String heroId) {
        if (heroId == null) {
            return;
        }
        String cleanedHeroId = heroId.trim();
        if (!cleanedHeroId.isEmpty() && !heroIds.contains(cleanedHeroId)) {
            heroIds.add(cleanedHeroId);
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

    public boolean involvesTeam(String teamId) {
        if (teamId == null) {
            return false;
        }
        String cleanedTeamId = teamId.trim();
        return cleanedTeamId.equals(teamAId) || cleanedTeamId.equals(teamBId);
    }

    public boolean involvesHero(String heroId) {
        if (heroId == null) {
            return false;
        }
        return heroIds.contains(heroId.trim());
    }

    public boolean involvesPlayer(String playerId) {
        if (playerId == null) {
            return false;
        }
        String cleanedPlayerId = playerId.trim();
        return playerIds.contains(cleanedPlayerId) || cleanedPlayerId.equals(mvpPlayerId);
    }

    @Override
    public String getReport() {
        return String.format(
                "Match[id=%s, date=%s, teams=%s vs %s, winner=%s, result=%s, heroes=%s, players=%s, mvp=%s, notes=%s]",
                matchId, date, teamAId, teamBId, winningTeamId, result.getDisplayName(),
                String.join("|", heroIds), String.join("|", playerIds), mvpPlayerId, notes
        );
    }
}
