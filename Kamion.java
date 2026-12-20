package truckmanager;

public class Kamion {

    private String marka;
    private String model;
    private int godiste;
    private String registracija;
    private double kilometraza;

    public Kamion(String marka, String model, int godiste,
                  String registracija, double kilometraza) {
        this.marka = marka;
        this.model = model;
        this.godiste = godiste;
        this.registracija = registracija;
        this.kilometraza = kilometraza;
    }

    public String getMarka() {
        return marka;
    }

    public String getModel() {
        return model;
    }

    public int getGodiste() {
        return godiste;
    }

    public String getRegistracija() {
        return registracija;
    }

    public double getKilometraza() {
        return kilometraza;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setGodiste(int godiste) {
        this.godiste = godiste;
    }

    public void setRegistracija(String registracija) {
        this.registracija = registracija;
    }

    public void setKilometraza(double kilometraza) {
        this.kilometraza = kilometraza;
    }

    public String toString() {
        return marka + " " + model;
    }
}