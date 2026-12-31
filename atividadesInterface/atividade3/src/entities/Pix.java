package entities;

import util.MetodoPagamento;

public class Pix implements  MetodoPagamento{

    @Override
    public boolean processarPagamento(double valor) {
        valor -= valor*0.1;
        System.out.println("O valor no Pix fica: "+valor);
        return true;
    }

}
