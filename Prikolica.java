package truckmanager;

public class Prikolica {

    private String oznaka;
    private String registracija;
    private double duzina;
    private double nosivost;
    private boolean slobodna;

    public Prikolica(String oznaka, String registracija,
                     double duzina, double nosivost) {

        this.oznaka = oznaka;
        this.registracija = registracija;
        setDuzina(duzina);
        setNosivost(nosivost);
        this.slobodna = true;
    }

    public String getOznaka() {
        return oznaka;
    }

    public String getRegistracija() {
        return registracija;
    }

    public double getDuzina() {
        return duzina;
    }

    public double getNosivost() {
        return nosivost;
    }

    public boolean isSlobodna() {
        return slobodna;
    }

    public void setDuzina(double duzina) {
        if (duzina <= 0) {
            throw new IllegalArgumentException(
                "Dužina mora biti veća od nule!"
            );
        }
        this.duzina = duzina;
    }

    public void setNosivost(double nosivost) {
        if (nosivost <= 0) {
            throw new IllegalArgumentException(
                "Nosivost mora biti veća od nule!"
            );
        }
        this.nosivost = nosivost;
    }

    public void koristiSe() {
        if (!slobodna) {
            throw new IllegalStateException(
                "Prikolica je već zauzeta!"
            );
        }
        slobodna = false;
    }

    public void oslobodi() {
        slobodna = true;
    }

    @Override
    public String toString() {
        return oznaka + " | Registracija: " + registracija
                + " | Dužina: " + duzina + " m"
                + " | Nosivost: " + nosivost + " t"
                + " | Status: " + (slobodna ? "Slobodna" : "Zauzeta");
    }
}

