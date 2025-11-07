package Bridge.Exemplo2;

public class BuyUltraSuperPremiumAccount extends BuyPremiumAccount {
    public BuyUltraSuperPremiumAccount(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    public void assinar() {

    }
}
