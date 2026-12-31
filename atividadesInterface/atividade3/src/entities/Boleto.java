package entities;

import util.MetodoPagamento;

public class Boleto implements  MetodoPagamento{

    @Override
    public boolean processarPagamento(double valor) {
        System.out.println(valor);
        return true;
    }

}
