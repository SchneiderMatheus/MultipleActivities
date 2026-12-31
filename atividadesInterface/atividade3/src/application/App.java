package application;

import entities.CartaoCredito;
import util.CarrinhoDeCompras;

public class App {
    public static void main(String[] args) throws Exception {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.finalizarCompra(new CartaoCredito());
    }
}
