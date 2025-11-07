package Bridge.Exemplo2;

public abstract class BuyPremiumAccount {
    protected PaymentMethod paymentMethod;

    public BuyPremiumAccount(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public abstract void assinar();
}
