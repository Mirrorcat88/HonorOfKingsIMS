package hok;

import hok.service.GameDataManager;
import hok.service.AdminService;
import hok.service.AuthenticationService;
import hok.service.PlayerProfileService;
import hok.service.RankingService;
import hok.service.RecommendationService;
import hok.service.SearchService;
import hok.storage.FileStorageService;
import hok.util.AdminMenuHandler;
import hok.util.InputHelper;

public class Main {
    private GameDataManager dataManager;
    private AdminMenuHandler adminMenuHandler;
    private AdminService adminService;
    private AuthenticationService authService;
    private PlayerProfileService playerProfileService;
    private RankingService rankingService;
    private RecommendationService recommendationService;
    private SearchService searchService;
    private FileStorageService storageService;
    private InputHelper inputHelper;
    private boolean running;

    public Main() {
        dataManager = new GameDataManager();
        dataManager.initializeData();
        adminService = new AdminService(dataManager);
        authService = new AuthenticationService(dataManager);
        playerProfileService = new PlayerProfileService(dataManager, authService);
        rankingService = new RankingService(dataManager);
        recommendationService = new RecommendationService(dataManager);
        searchService = new SearchService(dataManager);
        storageService = new FileStorageService("data");
        inputHelper = new InputHelper();
        adminMenuHandler = new AdminMenuHandler(inputHelper, adminService);
        running = true;
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        System.out.println("Honor of Kings Information Management System");
        while (running) {
            showMainMenu();
            int choice = inputHelper.readMenuChoice(0, 12);
            handleMenuChoice(choice);
        }
        System.out.println("Goodbye.");
    }

    private void showMainMenu() {
        System.out.println();
        System.out.println("===== Main Menu =====");
        System.out.println("Current User: " + authService.getCurrentUserSummary());
        System.out.println("1. Login / Logout");
        System.out.println("2. Player Lookup");
        System.out.println("3. Team Overview");
        System.out.println("4. Hero Details");
        System.out.println("5. Equipment Statistics");
        System.out.println("6. Match History");
        System.out.println("7. Leaderboard");
        System.out.println("8. Recommendation");
        System.out.println("9. Admin Data Management");
        System.out.println("10. Save Data");
        System.out.println("11. Load Data");
        System.out.println("12. Edit My Profile");
        System.out.println("0. Exit");
    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                handleLoginLogout();
                break;
            case 2:
                handlePlayerLookup();
                break;
            case 3:
                handleTeamOverview();
                break;
            case 4:
                handleHeroDetails();
                break;
            case 5:
                System.out.println(rankingService.getEquipmentStatisticsReport());
                break;
            case 6:
                handleMatchHistory();
                break;
            case 7:
                handleLeaderboard();
                break;
            case 8:
                handleRecommendation();
                break;
            case 9:
                handleAdminDataManagement();
                break;
            case 10:
                handleSaveData();
                break;
            case 11:
                handleLoadData();
                break;
            case 12:
                handleEditMyProfile();
                break;
            case 0:
                running = false;
                break;
            default:
                System.out.println("Unknown option.");
        }
    }

    private void showPlaceholder(String featureName) {
        System.out.println(featureName + " will be implemented in a later stage.");
    }

    private void handleLoginLogout() {
        if (authService.isLoggedIn()) {
            boolean shouldLogout = inputHelper.readYesNo("Logout current user " + authService.getCurrentUserSummary() + "?");
            if (shouldLogout) {
                authService.logout();
                System.out.println("Logged out successfully.");
            } else {
                System.out.println("Logout cancelled.");
            }
            return;
        }

        String username = inputHelper.readString("Username: ");
        String password = inputHelper.readString("Password: ");
        if (authService.login(username, password)) {
            System.out.println("Login successful. Current user: " + authService.getCurrentUserSummary());
        } else {
            System.out.println("Login failed. Please check username and password.");
        }
    }

    private void handleAdminDataManagement() {
        if (!authService.isAdmin()) {
            System.out.println("Access denied. Please login as an admin to use Admin Data Management.");
            return;
        }
        adminMenuHandler.run();
    }

    private void handlePlayerLookup() {
        String keyword = inputHelper.readString("Enter player ID or name: ");
        System.out.println(searchService.getPlayerLookupReport(keyword));
    }

    private void handleTeamOverview() {
        String keyword = inputHelper.readString("Enter team ID or name: ");
        System.out.println(searchService.getTeamOverviewReport(keyword));
    }

    private void handleHeroDetails() {
        String heroName = inputHelper.readString("Enter hero name or ID: ");
        System.out.println(searchService.getHeroDetailsReport(heroName));
    }

    private void handleMatchHistory() {
        System.out.println("1. Search by player");
        System.out.println("2. Search by team");
        int choice = inputHelper.readInt("Choose match history type: ", 1, 2);
        int lastN = inputHelper.readInt("Enter last N matches to display: ", 1, 1000);
        if (choice == 1) {
            String keyword = inputHelper.readString("Enter player ID or name: ");
            System.out.println(rankingService.getMatchHistoryForPlayer(keyword, lastN));
        } else {
            String keyword = inputHelper.readString("Enter team ID or name: ");
            System.out.println(rankingService.getMatchHistoryForTeam(keyword, lastN));
        }
    }

    private void handleLeaderboard() {
        int topX = inputHelper.readInt("Enter top X players to display: ", 1, 1000);
        System.out.println(rankingService.getLeaderboardReport(topX));
    }

    private void handleRecommendation() {
        System.out.println("1. Recommend equipment for hero");
        System.out.println("2. Recommend equipment for player");
        int choice = inputHelper.readInt("Choose recommendation type: ", 1, 2);
        if (choice == 1) {
            String keyword = inputHelper.readString("Enter hero name or ID: ");
            System.out.println(recommendationService.recommendEquipmentForHero(keyword));
        } else {
            String keyword = inputHelper.readString("Enter player ID or name: ");
            System.out.println(recommendationService.recommendEquipmentForPlayer(keyword));
        }
    }

    private void handleEditMyProfile() {
        if (!playerProfileService.canEditCurrentPlayer()) {
            System.out.println(playerProfileService.getEditAccessMessage());
            return;
        }

        System.out.println("===== Edit My Profile =====");
        System.out.println("Only your name and password can be changed.");
        String newName = inputHelper.readString("New name (leave blank to keep current): ");
        String newPassword = inputHelper.readString("New password (leave blank to keep current): ");
        System.out.println(playerProfileService.updateCurrentPlayerProfile(newName, newPassword));
    }

    private void handleSaveData() {
        if (!authService.isAdmin()) {
            System.out.println("Access denied. Please login as an admin to save data.");
            return;
        }
        storageService.saveAll(dataManager);
        System.out.println(storageService.getLastMessage());
    }

    private void handleLoadData() {
        if (!authService.isAdmin()) {
            System.out.println("Access denied. Please login as an admin to load data.");
            return;
        }
        storageService.loadAll(dataManager);
        authService.logout();
        System.out.println(storageService.getLastMessage());
        System.out.println("Current user logged out after loading data.");
    }
}
