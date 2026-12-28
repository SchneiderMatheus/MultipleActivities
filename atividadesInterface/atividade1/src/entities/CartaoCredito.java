package entities;

public class CartaoCredito implements MetodoPagamento {

    @Override
    public void processarPagament(double valor) {
        System.out.printf("Faturado no cartão de crédito R$%.2f%n",valor);
    }
    
}
