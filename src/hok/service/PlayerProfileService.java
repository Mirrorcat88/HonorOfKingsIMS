package hok.service;

import hok.model.Person;
import hok.model.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerProfileService {
    private GameDataManager dataManager;
    private AuthenticationService authService;

    public PlayerProfileService(GameDataManager dataManager, AuthenticationService authService) {
        this.dataManager = dataManager;
        this.authService = authService;
    }

    public boolean canEditCurrentPlayer() {
        return authService.getCurrentUser() instanceof Player;
    }

    public String getEditAccessMessage() {
        if (!authService.isLoggedIn()) {
            return "Please login as a player to edit your profile.";
        }
        if (authService.isAdmin()) {
            return "Edit My Profile is only for player users.";
        }
        return "Only player users can edit their own profile.";
    }

    public String updateCurrentPlayerProfile(String newName, String newPassword) {
        Person currentUser = authService.getCurrentUser();
        if (!(currentUser instanceof Player)) {
            return getEditAccessMessage();
        }

        Player player = (Player) currentUser;
        List<String> changedFields = new ArrayList<>();

        String cleanedName = clean(newName);
        if (!cleanedName.isEmpty() && !cleanedName.equals(player.getName())) {
            player.setName(cleanedName);
            changedFields.add("name");
        }

        String cleanedPassword = clean(newPassword);
        if (!cleanedPassword.isEmpty() && !cleanedPassword.equals(player.getPassword())) {
            player.setPassword(cleanedPassword);
            changedFields.add("password");
        }

        if (changedFields.isEmpty()) {
            return "No profile changes were made.";
        }

        dataManager.refreshIndexes();
        return "Profile updated successfully. Changed fields: " + String.join(", ", changedFields) + ".";
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
