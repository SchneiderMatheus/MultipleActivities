package entities;

import util.MetodoPagamento;

public class CartaoCredito implements MetodoPagamento {

    @Override
    public boolean processarPagamento(double valor) {
        valor += valor*0.5;
        System.out.println(valor);
        return true;
    }

}
