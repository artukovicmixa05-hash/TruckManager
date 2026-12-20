package truckmanager;

public class TeretniKamion extends Kamion {

    private double nosivost;

    public TeretniKamion(String marka, String model, int godiste,
                         String registracija, double kilometraza,
                         double nosivost) {

        super(marka, model, godiste, registracija, kilometraza);
        this.nosivost = nosivost;
    }

    public double getNosivost() {
        return nosivost;
    }

    public void setNosivost(double nosivost) {
        this.nosivost = nosivost;
    }

    @Override
    public String toString() {
        return getMarka() + " " + getModel()
                + " (Nosivost: " + nosivost + " t)";
    }
}

 