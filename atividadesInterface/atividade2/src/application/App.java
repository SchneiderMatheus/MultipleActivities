package application;

import entities.LampadaInteligente;
import entities.SmartTv;

public class App {
    public static void main(String[] args) throws Exception {
        LampadaInteligente lp = new LampadaInteligente();
        SmartTv tv = new SmartTv("Samsung 220");

        tv.conectarWifi();
        tv.desconectarWifi();
        tv.verificarAtualizacao();

        lp.conectarWifi();
        lp.desconectarWifi();
    }
}
