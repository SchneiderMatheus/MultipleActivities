package util;

public class CarrinhoDeCompras {
    public void finalizarCompra(MetodoPagamento metodo,double x){
        metodo.processarPagamento(x);
    }
}
