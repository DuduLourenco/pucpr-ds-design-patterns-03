package Observer.Exemplo2;

public class ForumAuthor implements ForumObserver {
    @Override
    public void atualizar(String forumId, String acao) {
        System.out.printf("[Author] o seu forum (%s): %s\n", forumId, acao);
    }
}
