package Bridge.Exemplo1;

public class Auth2FADeleteGame extends Auth2FA {
    protected Method2FA method;

    @Override
    void autenticar() {
        method.confirmCode("123567");
    }
}
