package Bridge.Exemplo2;

public class PixPaymentMethod implements PaymentMethod {
    @Override
    public void processarPagamento(double Valor) {
        System.out.println("Pagamento sendo realizado via PIX!");
    }
}
