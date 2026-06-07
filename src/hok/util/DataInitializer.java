package hok.util;

import hok.enums.EquipmentType;
import hok.enums.HeroType;
import hok.enums.MatchResult;
import hok.model.Admin;
import hok.model.Equipment;
import hok.model.Hero;
import hok.model.MatchRecord;
import hok.model.Player;
import hok.model.Team;
import hok.service.GameDataManager;

import java.util.Arrays;

public class DataInitializer {
    private DataInitializer() {
    }

    public static void initialize(GameDataManager dataManager) {
        dataManager.clearAllData();
        createAdmins(dataManager);
        createEquipment(dataManager);
        createHeroes(dataManager);
        createPlayers(dataManager);
        createTeams(dataManager);
        createMatchRecords(dataManager);
        dataManager.refreshIndexes();
    }

    private static void createAdmins(GameDataManager dataManager) {
        dataManager.addAdmin(new Admin("a001", "System Admin", "admin", "admin123", 1));
    }

    private static void createEquipment(GameDataManager dataManager) {
        dataManager.addEquipment(new Equipment("e001", "Boots of Speed", EquipmentType.MOVEMENT, 710, 90, 4.2, "Basic movement item"));
        dataManager.addEquipment(new Equipment("e002", "Shadow Blade", EquipmentType.ATTACK, 2070, 72, 4.5, "Critical attack item"));
        dataManager.addEquipment(new Equipment("e003", "Endless Battle", EquipmentType.ATTACK, 2140, 84, 4.6, "High physical damage item"));
        dataManager.addEquipment(new Equipment("e004", "Bloodweeper", EquipmentType.ATTACK, 1740, 61, 4.1, "Physical lifesteal item"));
        dataManager.addEquipment(new Equipment("e005", "Storm Sword", EquipmentType.ATTACK, 910, 50, 3.8, "Early attack item"));
        dataManager.addEquipment(new Equipment("e006", "Savant Wrath", EquipmentType.MAGIC, 2300, 76, 4.7, "High magic power item"));
        dataManager.addEquipment(new Equipment("e007", "Void Staff", EquipmentType.MAGIC, 2110, 67, 4.3, "Magic penetration item"));
        dataManager.addEquipment(new Equipment("e008", "Holy Grail", EquipmentType.MAGIC, 1800, 42, 3.9, "Mana recovery item"));
        dataManager.addEquipment(new Equipment("e009", "Frost Staff", EquipmentType.MAGIC, 2100, 48, 4.0, "Magic slow item"));
        dataManager.addEquipment(new Equipment("e010", "Guardian Armor", EquipmentType.DEFENSE, 1960, 58, 4.2, "Physical defense item"));
        dataManager.addEquipment(new Equipment("e011", "Magic Cloak", EquipmentType.DEFENSE, 1980, 54, 4.1, "Magic defense item"));
        dataManager.addEquipment(new Equipment("e012", "Revival Armor", EquipmentType.DEFENSE, 2080, 65, 4.6, "Survival item"));
        dataManager.addEquipment(new Equipment("e013", "Red Jungle Blade", EquipmentType.JUNGLE, 750, 39, 3.9, "Physical jungle item"));
        dataManager.addEquipment(new Equipment("e014", "Blue Jungle Blade", EquipmentType.JUNGLE, 750, 36, 3.8, "Magic jungle item"));
        dataManager.addEquipment(new Equipment("e015", "Support Gem", EquipmentType.SUPPORT, 300, 45, 4.0, "Basic support item"));
        dataManager.addEquipment(new Equipment("e016", "Guardian Shield", EquipmentType.SUPPORT, 1900, 34, 4.2, "Team protection item"));
        dataManager.addEquipment(new Equipment("e017", "Swift Boots", EquipmentType.MOVEMENT, 710, 64, 4.0, "Attack speed boots"));
        dataManager.addEquipment(new Equipment("e018", "Resist Boots", EquipmentType.MOVEMENT, 710, 81, 4.4, "Control resistance boots"));
        dataManager.addEquipment(new Equipment("e019", "Piercing Spear", EquipmentType.ATTACK, 2020, 55, 4.1, "Armor penetration item"));
        dataManager.addEquipment(new Equipment("e020", "Aegis Shield", EquipmentType.DEFENSE, 2100, 46, 4.3, "Cooldown defense item"));
    }

    private static void createHeroes(GameDataManager dataManager) {
        dataManager.addHero(new Hero("h001", "Luban No7", HeroType.MARKSMAN, 2, 92, 35, 3100, Arrays.asList("e001", "e002", "e003", "e017")));
        dataManager.addHero(new Hero("h002", "Hou Yi", HeroType.MARKSMAN, 2, 88, 36, 3200, Arrays.asList("e002", "e003", "e004", "e017")));
        dataManager.addHero(new Hero("h003", "Sun Shangxiang", HeroType.MARKSMAN, 4, 94, 32, 3000, Arrays.asList("e002", "e003", "e019", "e017")));
        dataManager.addHero(new Hero("h004", "Daji", HeroType.MAGE, 1, 80, 28, 2900, Arrays.asList("e006", "e007", "e008", "e001")));
        dataManager.addHero(new Hero("h005", "Angela", HeroType.MAGE, 2, 85, 30, 2950, Arrays.asList("e006", "e007", "e009", "e018")));
        dataManager.addHero(new Hero("h006", "Zhuge Liang", HeroType.MAGE, 4, 87, 31, 3000, Arrays.asList("e006", "e007", "e014", "e018")));
        dataManager.addHero(new Hero("h007", "Arthur", HeroType.WARRIOR, 1, 76, 68, 3900, Arrays.asList("e010", "e012", "e018", "e019")));
        dataManager.addHero(new Hero("h008", "Lu Bu", HeroType.WARRIOR, 3, 91, 62, 4100, Arrays.asList("e003", "e010", "e012", "e019")));
        dataManager.addHero(new Hero("h009", "Hua Mulan", HeroType.WARRIOR, 4, 89, 58, 3800, Arrays.asList("e003", "e010", "e018", "e019")));
        dataManager.addHero(new Hero("h010", "Lan", HeroType.ASSASSIN, 5, 95, 40, 3300, Arrays.asList("e002", "e004", "e013", "e019")));
        dataManager.addHero(new Hero("h011", "Li Bai", HeroType.ASSASSIN, 5, 93, 38, 3250, Arrays.asList("e002", "e004", "e013", "e017")));
        dataManager.addHero(new Hero("h012", "Han Xin", HeroType.ASSASSIN, 5, 90, 39, 3350, Arrays.asList("e003", "e013", "e017", "e019")));
        dataManager.addHero(new Hero("h013", "Zhang Fei", HeroType.TANK, 2, 58, 90, 5200, Arrays.asList("e010", "e011", "e012", "e016")));
        dataManager.addHero(new Hero("h014", "Bai Qi", HeroType.TANK, 3, 62, 88, 5100, Arrays.asList("e010", "e011", "e020", "e018")));
        dataManager.addHero(new Hero("h015", "Yao", HeroType.SUPPORT, 2, 45, 55, 3500, Arrays.asList("e015", "e016", "e008", "e018")));
    }

    private static void createPlayers(GameDataManager dataManager) {
        dataManager.addPlayer(new Player("p001", "Fly", "p001", "player123", 18, "t001", Arrays.asList("h007", "h008", "h009"), 42, 30));
        dataManager.addPlayer(new Player("p002", "Hurt", "p002", "player123", 16, "t001", Arrays.asList("h001", "h002", "h003"), 36, 23));
        dataManager.addPlayer(new Player("p003", "Ming", "p003", "player123", 15, "t001", Arrays.asList("h013", "h014", "h015"), 34, 21));
        dataManager.addPlayer(new Player("p004", "JinYu", "p004", "player123", 17, "t001", Arrays.asList("h010", "h011", "h012"), 38, 25));
        dataManager.addPlayer(new Player("p005", "XiaoPang", "p005", "player123", 19, "t001", Arrays.asList("h006", "h010", "h012"), 45, 34));
        dataManager.addPlayer(new Player("p006", "YiNuo", "p006", "player123", 18, "t002", Arrays.asList("h001", "h002", "h003"), 44, 31));
        dataManager.addPlayer(new Player("p007", "Cat", "p007", "player123", 17, "t002", Arrays.asList("h004", "h005", "h006"), 39, 27));
        dataManager.addPlayer(new Player("p008", "Aze", "p008", "player123", 16, "t002", Arrays.asList("h007", "h008", "h014"), 35, 20));
        dataManager.addPlayer(new Player("p009", "WeiYang", "p009", "player123", 17, "t002", Arrays.asList("h010", "h011", "h012"), 37, 24));
        dataManager.addPlayer(new Player("p010", "ChangSheng", "p010", "player123", 15, "t002", Arrays.asList("h004", "h006", "h015"), 32, 19));
        dataManager.addPlayer(new Player("p011", "HuaHai", "p011", "player123", 19, "t003", Arrays.asList("h010", "h011", "h012"), 46, 35));
        dataManager.addPlayer(new Player("p012", "QingRong", "p012", "player123", 18, "t003", Arrays.asList("h004", "h005", "h006"), 43, 30));
        dataManager.addPlayer(new Player("p013", "TanRan", "p013", "player123", 16, "t003", Arrays.asList("h007", "h009", "h014"), 33, 20));
        dataManager.addPlayer(new Player("p014", "ZiYang", "p014", "player123", 17, "t003", Arrays.asList("h013", "h014", "h015"), 40, 28));
        dataManager.addPlayer(new Player("p015", "YiZheng", "p015", "player123", 16, "t003", Arrays.asList("h001", "h002", "h003"), 34, 22));
    }

    private static void createTeams(GameDataManager dataManager) {
        dataManager.addTeam(new Team("t001", "Wolves", "Chongqing", Arrays.asList("p001", "p002", "p003", "p004", "p005")));
        dataManager.addTeam(new Team("t002", "AG Super Play", "Chengdu", Arrays.asList("p006", "p007", "p008", "p009", "p010")));
        dataManager.addTeam(new Team("t003", "eStar Pro", "Wuhan", Arrays.asList("p011", "p012", "p013", "p014", "p015")));
    }

    private static void createMatchRecords(GameDataManager dataManager) {
        dataManager.addMatchRecord(new MatchRecord("m001", "2026-03-01", "t001", "t002", "t001", MatchResult.TEAM_A_WIN, Arrays.asList("h008", "h002", "h013", "h010", "h006"), participantsForTeams("t001", "t002"), "p001", "Wolves won through strong side lane pressure"));
        dataManager.addMatchRecord(new MatchRecord("m002", "2026-03-04", "t002", "t003", "t003", MatchResult.TEAM_B_WIN, Arrays.asList("h003", "h004", "h014", "h011", "h015"), participantsForTeams("t002", "t003"), "p011", "eStar Pro controlled jungle tempo"));
        dataManager.addMatchRecord(new MatchRecord("m003", "2026-03-08", "t001", "t003", "t003", MatchResult.TEAM_B_WIN, Arrays.asList("h007", "h001", "h010", "h005", "h013"), participantsForTeams("t001", "t003"), "p012", "Mid lane burst damage decided late fights"));
        dataManager.addMatchRecord(new MatchRecord("m004", "2026-03-12", "t003", "t002", "t002", MatchResult.TEAM_B_WIN, Arrays.asList("h012", "h006", "h015", "h003", "h008"), participantsForTeams("t003", "t002"), "p006", "AG Super Play carried through marksman scaling"));
        dataManager.addMatchRecord(new MatchRecord("m005", "2026-03-16", "t002", "t001", "t001", MatchResult.TEAM_B_WIN, Arrays.asList("h002", "h004", "h014", "h009", "h011"), participantsForTeams("t002", "t001"), "p005", "Wolves reversed after objective steal"));
        dataManager.addMatchRecord(new MatchRecord("m006", "2026-03-20", "t003", "t001", "t003", MatchResult.TEAM_A_WIN, Arrays.asList("h001", "h006", "h013", "h010", "h015"), participantsForTeams("t003", "t001"), "p011", "eStar Pro won early jungle battles"));
        dataManager.addMatchRecord(new MatchRecord("m007", "2026-03-24", "t001", "t002", "t002", MatchResult.TEAM_B_WIN, Arrays.asList("h008", "h003", "h015", "h012", "h004"), participantsForTeams("t001", "t002"), "p007", "AG Super Play used mage control well"));
        dataManager.addMatchRecord(new MatchRecord("m008", "2026-03-28", "t002", "t003", "t002", MatchResult.TEAM_A_WIN, Arrays.asList("h001", "h005", "h014", "h011", "h013"), participantsForTeams("t002", "t003"), "p009", "Jungle pressure created early lead"));
        dataManager.addMatchRecord(new MatchRecord("m009", "2026-04-01", "t001", "t003", "t001", MatchResult.TEAM_A_WIN, Arrays.asList("h009", "h002", "h013", "h010", "h006"), participantsForTeams("t001", "t003"), "p001", "Top lane split push opened the map"));
        dataManager.addMatchRecord(new MatchRecord("m010", "2026-04-05", "t003", "t002", "t003", MatchResult.TEAM_A_WIN, Arrays.asList("h012", "h004", "h015", "h003", "h014"), participantsForTeams("t003", "t002"), "p014", "Support vision helped secure final fight"));
    }

    private static java.util.List<String> participantsForTeams(String teamAId, String teamBId) {
        java.util.List<String> participants = new java.util.ArrayList<>();
        participants.addAll(playersForTeam(teamAId));
        participants.addAll(playersForTeam(teamBId));
        return participants;
    }

    private static java.util.List<String> playersForTeam(String teamId) {
        if ("t001".equals(teamId)) {
            return Arrays.asList("p001", "p002", "p003", "p004", "p005");
        }
        if ("t002".equals(teamId)) {
            return Arrays.asList("p006", "p007", "p008", "p009", "p010");
        }
        if ("t003".equals(teamId)) {
            return Arrays.asList("p011", "p012", "p013", "p014", "p015");
        }
        return Arrays.asList();
    }
}
