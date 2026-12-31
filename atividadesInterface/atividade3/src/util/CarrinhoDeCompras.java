package util;

public class CarrinhoDeCompras {
    public void finalizarCompra(MetodoPagamento metodo){
        metodo.processarPagamento(0);
    }
}
