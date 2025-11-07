package Observer.Exemplo1;

public class Admin implements Participant {
    @Override
    public void atualizar(String chatId, String acao) {
        System.out.printf("[ADMIN] %s do chat %s\n", acao, chatId);
    }
}
