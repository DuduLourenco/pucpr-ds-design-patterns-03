package Bridge.Exemplo2;

public class CreditCardPaymentMethod implements PaymentMethod {
    @Override
    public void processarPagamento(double Valor) {
        System.out.println("Pagamento sendo realizado via cartão de crédito!");
    }
}
