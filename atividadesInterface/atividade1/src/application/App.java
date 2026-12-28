package application;

import java.util.ArrayList;
import java.util.List;

import entities.CartaoCredito;
import entities.MetodoPagamento;
import entities.Pix;

public class App {
    public static void main(String[] args) throws Exception {
        List<MetodoPagamento> list = new ArrayList<>();
        list.add(new CartaoCredito());
        list.add(new Pix());

        for (MetodoPagamento metodoPagamento : list) {
            metodoPagamento.processarPagament(150);
        }
    }
}
