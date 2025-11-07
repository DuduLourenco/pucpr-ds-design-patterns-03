package Proxy.Exemplo2;

import Proxy.Exemplo1.UserP;

import java.util.ArrayList;

public class UserListReal implements UserList {
    private ArrayList<UserP> users;

    public UserListReal() {
        this.users = new ArrayList<>();
    }

    @Override
    public void getUsers() {
        System.out.println("<getusers>");
        for (UserP user: users) {
            System.out.printf("Name: %s\n\n", user.getName());
        }
        System.out.println("</getusers>");
    }

    @Override
    public void addUser(UserP user) {
        users.add(user);
    }

    @Override
    public void removeUser(UserP user) {
        users.remove(user);
    }
}
