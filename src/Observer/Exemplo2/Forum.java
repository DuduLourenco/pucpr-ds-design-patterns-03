package Observer.Exemplo2;

import java.util.ArrayList;

public class Forum {
    private String forumId;
    private ArrayList<ForumObserver> observers;

    public Forum(String forumId) {
        this.forumId = forumId;
        this.observers = new ArrayList<>();
    }

    public void addObserver(ForumObserver o) {
        observers.add(o);
    }

    public void addDenuncia() {
        notificar("denúncia recebida!");
    }

    public void removerDenuncia() {
        notificar("denúncia retirada!");
    }

    public void notificar(String acao) {
        for(ForumObserver o: observers) {
            o.atualizar(forumId, acao);
        }
    }
}
