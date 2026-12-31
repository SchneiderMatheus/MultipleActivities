package entities;

import util.MetodoPagamento;

public class CartaoCredito implements MetodoPagamento {

    @Override
    public boolean processarPagamento(double valor) {
        valor += valor*0.05;
        System.out.println("O valor no cartão fica: "+valor);
        return true;
    }

}
