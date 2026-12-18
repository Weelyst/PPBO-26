package id.ac.polinema.inheritance.tugas2;

public class TelevisiModern extends Televisi {
    private int channelAktif = 1;
    private String modusTampilan = "";
    private String judulDVD = "";

    public TelevisiModern(String merk, int jumlahChannel) {
        super(merk, jumlahChannel);
    }

    public int getChannelAktif() {
        return channelAktif;
    }

    public void pindahChannel(int channel) {
        if (channel >= 1 && channel <= jumlahChannel) {
            channelAktif = channel;
        }
    }

    public void gantiModusTampilan(String modus) {
        modusTampilan = modus;
    }

    public void masukkanDVD(String judul) {
        judulDVD = judul;
    }

    public void mainkanDVD() {
        System.out.println("Sedang memainkan DVD: " + (judulDVD.isEmpty() ? "kosong" : judulDVD));
    }
}
