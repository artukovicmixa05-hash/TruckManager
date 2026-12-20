package truckmanager;

public class KamionSaPrikolicom extends Kamion {

    private double duzinaPrikolice;

    public KamionSaPrikolicom(String marka, String model, int godiste,
                              String registracija, double kilometraza,
                              double duzinaPrikolice) {

        super(marka, model, godiste, registracija, kilometraza);
        this.duzinaPrikolice = duzinaPrikolice;
    }

    public double getDuzinaPrikolice() {
        return duzinaPrikolice;
    }

    public void setDuzinaPrikolice(double duzinaPrikolice) {
        this.duzinaPrikolice = duzinaPrikolice;
    }

    @Override
    public String toString() {
        return getMarka() + " " + getModel()
                + " (Prikolica: " + duzinaPrikolice + " m)";
    }
}