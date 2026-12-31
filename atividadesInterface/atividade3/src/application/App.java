package application;

import entities.Boleto;
import entities.CartaoCredito;
import entities.Pix;
import util.CarrinhoDeCompras;

public class App {
    public static void main(String[] args) throws Exception {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras(200.0);
        carrinho.finalizarCompra(new CartaoCredito());
        carrinho.finalizarCompra(new Pix());
        carrinho.finalizarCompra(new Boleto());
    }
}
