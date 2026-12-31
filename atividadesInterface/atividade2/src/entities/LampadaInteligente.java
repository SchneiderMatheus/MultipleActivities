package entities;

public class LampadaInteligente implements Conectavel {

    @Override
    public void conectarWifi() {
        System.out.println("Lampada Conectado a WIFI do Matheus");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("Lampada Desconectado da Wifi do Matheus");;
    }
    
}
