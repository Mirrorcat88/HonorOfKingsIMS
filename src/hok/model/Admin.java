package hok.model;

import hok.enums.Role;

public class Admin extends Person {
    private int permissionLevel;

    public Admin(String id, String name, String username, String password, int permissionLevel) {
        super(id, name, username, password, Role.ADMIN);
        this.permissionLevel = permissionLevel;
    }

    public int getPermissionLevel() {
        return permissionLevel;
    }

    public void setPermissionLevel(int permissionLevel) {
        this.permissionLevel = permissionLevel;
    }
}
