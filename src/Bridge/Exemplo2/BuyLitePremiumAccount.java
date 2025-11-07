package Bridge.Exemplo2;

public class BuyLitePremiumAccount extends BuyPremiumAccount {
    public BuyLitePremiumAccount(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    public void assinar() {
        System.out.println("Assinando com Premium Lite!");
        paymentMethod.processarPagamento(500);
    }
}
