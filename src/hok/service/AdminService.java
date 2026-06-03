package hok.service;

import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;

public class AdminService {
    private GameDataManager dataManager;

    public AdminService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public String listPlayers() {
        StringBuilder report = new StringBuilder("===== Players =====\n");
        for (Player player : dataManager.getAllPlayers()) {
            report.append(player.getReport()).append("\n");
        }
        return report.toString();
    }

    public String addPlayer(Player player) {
        if (dataManager.addPlayer(player)) {
            return "Player added successfully.";
        }
        return "Failed to add player. Check duplicate ID or username.";
    }

    public String updatePlayer(Player player) {
        if (dataManager.updatePlayer(player)) {
            return "Player updated successfully.";
        }
        return "Failed to update player. Check ID and duplicate username.";
    }

    public String deletePlayer(String playerId) {
        if (dataManager.deletePlayer(playerId)) {
            return "Player deleted. Warning: related team or match references are not fully cleaned automatically.";
        }
        return "Player not found.";
    }

    public String listHeroes() {
        StringBuilder report = new StringBuilder("===== Heroes =====\n");
        for (Hero hero : dataManager.getAllHeroes()) {
            report.append(hero.getReport()).append("\n");
        }
        return report.toString();
    }

    public String addHero(Hero hero) {
        if (dataManager.addHero(hero)) {
            return "Hero added successfully.";
        }
        return "Failed to add hero. Check duplicate ID.";
    }

    public String updateHero(Hero hero) {
        if (dataManager.updateHero(hero)) {
            return "Hero updated successfully.";
        }
        return "Failed to update hero. Check hero ID.";
    }

    public String deleteHero(String heroId) {
        if (dataManager.deleteHero(heroId)) {
            return "Hero deleted. Warning: player ownership and match references are not fully cleaned automatically.";
        }
        return "Hero not found.";
    }

    public String listEquipment() {
        StringBuilder report = new StringBuilder("===== Equipment =====\n");
        for (Equipment item : dataManager.getAllEquipment()) {
            report.append(item.getReport()).append("\n");
        }
        return report.toString();
    }

    public String addEquipment(Equipment item) {
        if (dataManager.addEquipment(item)) {
            return "Equipment added successfully.";
        }
        return "Failed to add equipment. Check duplicate ID.";
    }

    public String updateEquipment(Equipment item) {
        if (dataManager.updateEquipment(item)) {
            return "Equipment updated successfully.";
        }
        return "Failed to update equipment. Check equipment ID.";
    }

    public String deleteEquipment(String equipmentId) {
        if (dataManager.deleteEquipment(equipmentId)) {
            return "Equipment deleted. Warning: hero compatibility references are not fully cleaned automatically.";
        }
        return "Equipment not found.";
    }

    public String listTeams() {
        StringBuilder report = new StringBuilder("===== Teams =====\n");
        for (Team team : dataManager.getAllTeams()) {
            report.append(team.getReport()).append("\n");
        }
        return report.toString();
    }

    public String addTeam(Team team) {
        if (dataManager.addTeam(team)) {
            return "Team added successfully.";
        }
        return "Failed to add team. Check duplicate ID.";
    }

    public String updateTeam(Team team) {
        if (dataManager.updateTeam(team)) {
            return "Team updated successfully.";
        }
        return "Failed to update team. Check team ID.";
    }

    public String deleteTeam(String teamId) {
        if (dataManager.deleteTeam(teamId)) {
            return "Team deleted. Warning: player team IDs and match references are not fully cleaned automatically.";
        }
        return "Team not found.";
    }

    public String listMatchRecords() {
        StringBuilder report = new StringBuilder("===== Match Records =====\n");
        for (MatchRecord record : dataManager.getAllMatchRecords()) {
            report.append(record.getReport()).append("\n");
        }
        return report.toString();
    }

    public String addMatchRecord(MatchRecord record) {
        if (dataManager.addMatchRecord(record)) {
            return "Match record added successfully.";
        }
        return "Failed to add match record. Check duplicate ID.";
    }

    public String updateMatchRecord(MatchRecord record) {
        if (dataManager.updateMatchRecord(record)) {
            return "Match record updated successfully.";
        }
        return "Failed to update match record. Check match ID.";
    }

    public String deleteMatchRecord(String matchId) {
        if (dataManager.deleteMatchRecord(matchId)) {
            return "Match record deleted.";
        }
        return "Match record not found.";
    }
}
