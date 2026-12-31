package application;

import entities.Boleto;
import entities.CartaoCredito;
import entities.Pix;
import util.CarrinhoDeCompras;

public class App {
    public static void main(String[] args) throws Exception {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.finalizarCompra(new CartaoCredito(), 200);
        carrinho.finalizarCompra(new Pix(), 200);
        carrinho.finalizarCompra(new Boleto(), 200);
    }
}
