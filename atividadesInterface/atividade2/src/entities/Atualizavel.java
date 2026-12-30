package entities;

public interface Atualizavel {
    public abstract String getVersaoFirmware();

    public default void verificarAtualizacao(){
        System.out.println("Verificando atualizaçoes para a versão "+getVersaoFirmware());
    }
}
