package Observer.Exemplo2;

public class GameHubModerator implements ForumObserver {
    @Override
    public void atualizar(String forumId, String acao) {
        System.out.printf("[Moderator] O forum (%s): %s\n", forumId, acao);
    }
}
