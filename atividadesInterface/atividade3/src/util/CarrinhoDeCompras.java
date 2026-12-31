package util;

public class CarrinhoDeCompras {

    private Double valorTotal;

    public CarrinhoDeCompras(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void finalizarCompra(MetodoPagamento metodo) {
        boolean aprovado = metodo.processarPagamento(this.valorTotal);
        if (aprovado) {
            System.out.println("Compra confirmada com sucesso!\n");
        } else {
            System.out.println("Falha ao processar pagamento.\n");
        }
    }
}
