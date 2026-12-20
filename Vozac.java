package truckmanager;

public class Vozac {

    private String ime;
    private String prezime;
    private String brojDozvole;
    private int godineIskustva;

    public Vozac(String ime, String prezime,
                 String brojDozvole, int godineIskustva) {

        this.ime = ime;
        this.prezime = prezime;
        this.brojDozvole = brojDozvole;
        this.godineIskustva = godineIskustva;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getBrojDozvole() {
        return brojDozvole;
    }

    public int getGodineIskustva() {
        return godineIskustva;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public void setBrojDozvole(String brojDozvole) {
        this.brojDozvole = brojDozvole;
    }

    public void setGodineIskustva(int godineIskustva) {
        this.godineIskustva = godineIskustva;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }
}

 
 