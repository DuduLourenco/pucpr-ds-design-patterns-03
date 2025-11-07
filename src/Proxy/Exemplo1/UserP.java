package Proxy.Exemplo1;

public class UserP {
    private String name;
    private String[] permissions;

    public UserP(String name, String[] permissions) {
        this.name = name;
        this.permissions = permissions;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[] getPermissions() {
        return permissions;
    }

    public void setPermissions(String[] permissions) {
        this.permissions = permissions;
    }

    public boolean hasPermission(String permission) {
        for (String p: permissions) {
            if (p.equals(permission)) {
                return true;
            }
        }

        return false;
    }
}
