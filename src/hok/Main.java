package hok;

import hok.service.GameDataManager;
import hok.util.InputHelper;

public class Main {
    private GameDataManager dataManager;
    private InputHelper inputHelper;
    private boolean running;

    public Main() {
        dataManager = new GameDataManager();
        dataManager.initializeData();
        inputHelper = new InputHelper();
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
            int choice = inputHelper.readMenuChoice(0, 11);
            handleMenuChoice(choice);
        }
        System.out.println("Goodbye.");
    }

    private void showMainMenu() {
        System.out.println();
        System.out.println("===== Main Menu =====");
        System.out.println("1. Login");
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
        System.out.println("0. Exit");
    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                showPlaceholder("Login");
                break;
            case 2:
                showPlaceholder("Player Lookup");
                break;
            case 3:
                showPlaceholder("Team Overview");
                break;
            case 4:
                showPlaceholder("Hero Details");
                break;
            case 5:
                showPlaceholder("Equipment Statistics");
                break;
            case 6:
                showPlaceholder("Match History");
                break;
            case 7:
                showPlaceholder("Leaderboard");
                break;
            case 8:
                showPlaceholder("Recommendation");
                break;
            case 9:
                showPlaceholder("Admin Data Management");
                break;
            case 10:
                showPlaceholder("Save Data");
                break;
            case 11:
                showPlaceholder("Load Data");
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
}
