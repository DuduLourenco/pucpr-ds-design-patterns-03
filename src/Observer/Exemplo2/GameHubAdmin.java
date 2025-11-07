package Observer.Exemplo2;

public class GameHubAdmin implements ForumObserver {
    @Override
    public void atualizar(String forumId, String acao) {
        System.out.printf("[Admin] O forum (%s): %s\n", forumId, acao);
    }
}
