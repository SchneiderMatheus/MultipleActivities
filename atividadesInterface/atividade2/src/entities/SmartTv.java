package entities;

public class SmartTv implements Conectavel, Atualizavel {

    private String versaoFirmware;


    public SmartTv(String versaoFirmware) {
        this.versaoFirmware = versaoFirmware;
    }

    @Override
    public void conectarWifi() {
        System.out.println("SmartTV conectada ao Wi-Fi.");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("SmartTV desconectada do Wi-Fi.");
    }

    @Override
    public String getVersaoFirmware() {
        return this.versaoFirmware;
    }

}
