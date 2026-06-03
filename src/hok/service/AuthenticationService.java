package hok.service;

import hok.enums.Role;
import hok.model.Admin;
import hok.model.Person;
import hok.model.Player;

public class AuthenticationService {
    private GameDataManager dataManager;
    private Person currentUser;

    public AuthenticationService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public boolean login(String username, String password) {
        String cleanedUsername = safe(username);
        String cleanedPassword = safe(password);

        Admin admin = dataManager.findAdminByUsername(cleanedUsername);
        if (admin != null && admin.getPassword().equals(cleanedPassword)) {
            currentUser = admin;
            return true;
        }

        Player player = dataManager.findPlayerByUsername(cleanedUsername);
        if (player != null && player.getPassword().equals(cleanedPassword)) {
            currentUser = player;
            return true;
        }

        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public Person getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == Role.ADMIN;
    }

    public boolean isPlayer() {
        return currentUser != null && currentUser.getRole() == Role.PLAYER;
    }

    public String getCurrentUserSummary() {
        if (currentUser == null) {
            return "Not logged in";
        }
        return currentUser.getName() + " (" + currentUser.getRole().getDisplayName() + ")";
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}
