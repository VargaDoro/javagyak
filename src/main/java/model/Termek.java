package model;

public class Termek {

    private final String kod;
    private final int ar;
    private final String leiras;
    private final int afa;

    public Termek(String kod, int ar, String leiras, int afa) {
        this.kod = kod;
        this.ar = ar;
        this.leiras = leiras;
        this.afa = afa;
    }

    public String getKod() {
        return kod;
    }

    public int getAr() {
        return ar;
    }

    public String getLeiras() {
        return leiras;
    }

    public int getAfa() {
        return afa;
    }

    // Domain viselkedés (OK)
    public double bruttoAr() {
        return ar * (1 + afa / 100.0);
    }

    public double bruttoAr(double kulonAfa) {
        return ar * (1 + kulonAfa / 100.0);
    }

    @Override
    public String toString() {
        return "Termek{" +
                "kod='" + kod + '\'' +
                ", ar=" + ar +
                ", leiras='" + leiras + '\'' +
                ", afa=" + afa +
                '}';
    }
}