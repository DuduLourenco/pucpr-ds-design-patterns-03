package Proxy.Exemplo2;

import Proxy.Exemplo1.UserP;

public class UserListProxy implements UserList {
    private UserListReal userListReal;
    private UserP loggedUser;

    public UserListProxy(UserP loggedUser) {
        this.userListReal = new UserListReal();
        this.loggedUser = loggedUser;
    }

    @Override
    public void getUsers() {
        if (isAllowed("user:read")) {
            userListReal.getUsers();
        }
    }

    @Override
    public void addUser(UserP user) {
        if (isAllowed("user:add")) {
            userListReal.addUser(user);
        }
    }

    @Override
    public void removeUser(UserP user) {
        if (isAllowed("user:remove")) {
            userListReal.removeUser(user);
        }
    }

    public void setLoggedUser(UserP loggedUser) {
        this.loggedUser = loggedUser;
    }

    private boolean isAllowed(String permission) {
        boolean isAllowed = this.loggedUser.hasPermission(permission);

        if(!isAllowed) {
            System.out.println("O usuário não tem permissão para executar a ação!!!");
        }

        return isAllowed;
    }
}
