package Proxy.Exemplo1;

import java.util.ArrayList;

public class GameListReal implements GameList {
    private ArrayList<Game> games;

    public GameListReal() {
        this.games = new ArrayList<>();
    }

    @Override
    public void getGames() {
        System.out.println("<getgames>");
        for (Game game: games) {
            System.out.printf("Name: %s\nCategory: %s\n\n", game.getName(), game.getCategory());
        }
        System.out.println("</getgames>");
    }

    @Override
    public void addGame(Game game) {
        games.add(game);
    }

    @Override
    public void removeGame(Game game) {
        games.remove(game);
    }
}
