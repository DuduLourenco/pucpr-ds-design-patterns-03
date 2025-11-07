package Bridge.Exemplo1;

public class EmailMethod2FA implements Method2FA {
    @Override
    public void confirmCode(String code) {
        System.out.printf("Confirmando o código (%s) recebido via Email.\n");
    }
}
