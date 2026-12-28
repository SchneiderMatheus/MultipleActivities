package entities;

public class Pix implements MetodoPagamento {

    @Override
    public void processarPagament(double valor) {
        System.out.printf("Pagamento por pix realizado no valor de R$%.2f%n",valor);;
    }
    
}
