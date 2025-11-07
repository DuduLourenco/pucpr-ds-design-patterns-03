package Proxy.Exemplo1;

public class GameListProxy implements GameList {
    private GameListReal gameListReal;
    private UserP loggedUser;

    public GameListProxy(UserP loggedUser) {
        this.gameListReal = new GameListReal();
        this.loggedUser = loggedUser;
    }

    @Override
    public void getGames() {
        if (isAllowed("games:read")) {
            gameListReal.getGames();
        }
    }

    @Override
    public void addGame(Game game) {
        if (isAllowed("games:add")) {
            gameListReal.addGame(game);
        }
    }

    @Override
    public void removeGame(Game game) {
        if (isAllowed("games:remove")) {
            gameListReal.removeGame(game);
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
