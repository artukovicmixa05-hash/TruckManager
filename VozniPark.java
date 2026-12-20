package truckmanager;

import java.util.ArrayList;

public class VozniPark {

    private ArrayList<Kamion> kamioni;
    private ArrayList<Vozac> vozaci;
    private ArrayList<Prikolica> prikolice;

    public VozniPark() {

        kamioni = new ArrayList<>();
        vozaci = new ArrayList<>();
        prikolice = new ArrayList<>();

        kamioni.add(new TeretniKamion(
            "Mercedes-Benz", "Actros", 2022,
            "ZR-123-AB", 150000, 25
        ));

        kamioni.add(new KamionSaPrikolicom(
            "Volvo", "FH16", 2021,
            "ZR-456-CD", 180000, 13.6
        ));

        kamioni.add(new TeretniKamion(
            "MAN", "TGX", 2023,
            "NS-789-EF", 95000, 20
        ));

        vozaci.add(new Vozac(
            "Marko", "Markovic", "123456", 8
        ));

        vozaci.add(new Vozac(
            "Nikola", "Nikolic", "654321", 5
        ));
        prikolice.add(new Prikolica(
                "P001", "AA-021-ZR", 13.6, 24
            ));

            prikolice.add(new Prikolica(
                "P002", "ER-087-NS", 12.0, 20
            ));

            prikolice.add(new Prikolica(
                "P003", "PT-345-BG", 10.5, 18
            ));
            
            prikolice.get(0).koristiSe();
        }

        public void dodajKamion(Kamion kamion) {
            kamioni.add(kamion);
        }

        public void obrisiKamion(int indeks) {
            if (indeks >= 0 && indeks < kamioni.size()) {
                kamioni.remove(indeks);
            }
        }

        public ArrayList<Kamion> getKamioni() {
            return kamioni;
        }

        public int brojKamiona() {
            return kamioni.size();
        }

        public void dodajVozaca(Vozac vozac) {
            vozaci.add(vozac);
        }

        public void obrisiVozaca(int indeks) {
            if (indeks >= 0 && indeks < vozaci.size()) {
                vozaci.remove(indeks);
            }
        }

        public ArrayList<Vozac> getVozaci() {
            return vozaci;
        }

        public int brojVozaca() {
            return vozaci.size();
        }


        public void dodajPrikolicu(Prikolica prikolica) {
            prikolice.add(prikolica);
        }

        public void obrisiPrikolicu(int indeks) {
            if (indeks >= 0 && indeks < prikolice.size()) {
                prikolice.remove(indeks);
            }
        }

        public ArrayList<Prikolica> getPrikolice() {
            return prikolice;
        }

        public int brojPrikolica() {
            return prikolice.size();
        }
    }
