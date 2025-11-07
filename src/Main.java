import Facade.Exemplo1.Body;
import Facade.Exemplo1.Footer;
import Facade.Exemplo1.Header;
import Facade.Exemplo1.LayoutFacade;
import Facade.Exemplo2.AdminPermissions;
import Facade.Exemplo2.ForumManagerPermissions;
import Facade.Exemplo2.GameManagerPermissions;
import Facade.Exemplo2.UserPermissionsFacade;
import Observer.Exemplo1.Admin;
import Observer.Exemplo1.Chat;
import Observer.Exemplo1.User;
import Observer.Exemplo2.Forum;
import Observer.Exemplo2.ForumAuthor;
import Observer.Exemplo2.GameHubAdmin;
import Observer.Exemplo2.GameHubModerator;
import Proxy.Exemplo1.Game;
import Proxy.Exemplo1.GameListProxy;
import Proxy.Exemplo1.UserP;

import java.util.ArrayList;

public class Main {
    public static void facade() {
        System.out.println("FACADE");
        System.out.println("Exemplo 01");

        Header header = new Header("GameHub", "Rastrei de maneira fácil seus jogos.");
        Body body = new Body("Lista de Jogos:\n1 - GTA 6\n2 - Fifa 28\n3 - Skyrim");
        Footer footer = new Footer("Todos os direitos reservados");

        LayoutFacade layoutFacade = new LayoutFacade(header, body, footer);
        layoutFacade.montarLayout();

        System.out.println("Exemplo 02");

        GameManagerPermissions gmp = new GameManagerPermissions();
        ForumManagerPermissions fmp = new ForumManagerPermissions();
        AdminPermissions ap = new AdminPermissions();

        UserPermissionsFacade userPermissionsFacade = new UserPermissionsFacade(gmp, fmp, ap);
        userPermissionsFacade.verificarPermissao("game:update");
        userPermissionsFacade.verificarPermissao("admin:delete");
    }

    public static void observer() {
        System.out.println("OBSERVER");
        System.out.println("Exemplo 01");

        User u = new User();
        Admin a = new Admin();

        Chat chat = new Chat("980");
        chat.addParticipant(u);
        chat.addParticipant(a);
        chat.removerParticipant(u);

        System.out.println("Exemplo 02");

        ForumAuthor forumAuthor = new ForumAuthor();
        GameHubModerator moderator = new GameHubModerator();
        GameHubAdmin admin = new GameHubAdmin();

        Forum forum = new Forum("forum-001");
        forum.addObserver(forumAuthor);
        forum.addObserver(moderator);
        forum.addObserver(admin);

        forum.addDenuncia();
        forum.removerDenuncia();
    }

    public static void bridge() {
        System.out.println("BRIDGE");
        System.out.println("Exemplo 01");
    }

    public static void proxy() {
        System.out.println("PROXY");
        System.out.println("Exemplo 01");

        Game gta = new Game("GTA 6", "Ação e Aventura");
        Game lol = new Game("League of Legends", "MOBA");
        Game expedition33 = new Game("Clair Obscur: Expedition 33", "RPG de ação");

        String[] adminPermissions = {"games:read", "games:add", "games:remove"};
        UserP admin = new UserP("Eduardo Lourenço", adminPermissions);

        String[] userPermissions = {"games:read"};
        UserP user = new UserP("Joaquim Santiago", userPermissions);

        GameListProxy gameListProxy = new GameListProxy(admin);
        gameListProxy.getGames();

        gameListProxy.addGame(gta);
        gameListProxy.addGame(lol);
        gameListProxy.addGame(expedition33);

    }

    public static void main(String[] args) {
        facade();
        observer();
        bridge();
        proxy();
    }
}
