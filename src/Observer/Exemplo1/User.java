package Observer.Exemplo1;

public class User implements Participant {
    @Override
    public void atualizar(String chatId, String acao) {
        System.out.printf("[USER] %s do chat %s\n", acao, chatId);
    }
}
