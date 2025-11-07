package Observer.Exemplo1;

import java.util.ArrayList;

public class Chat {
    private String chatId;
    private ArrayList<Participant> participants;

    public Chat(String chatId) {
        this.chatId = chatId;
        this.participants = new ArrayList<>();
    }

    public void addParticipant(Participant p) {
        participants.add(p);
        notificar("foi adicionado");
    }

    public void removerParticipant(Participant p) {
        participants.remove(p);
        notificar("foi removido");
    }

    private void notificar(String acao) {
        for(Participant p: participants) {
            p.atualizar(this.chatId, acao);
        }
    }
}
