package truckmanager;

import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.*;
import javax.swing.SwingUtilities;

public class TruckManagerGUI extends JFrame {

    private VozniPark vozniPark;
    private DefaultTableModel model;
    private JTable tabela;
    private JLabel brojStavki;
    private JLabel naslovTabele;

    private boolean prikazVozaca = false;
    private boolean prikazPrikolica = false;

    private Color tamnoPlava = new Color(25, 39, 58);
    private Color narandzasta = new Color(238, 145, 55);
    private Color svetlaPozadina = new Color(242, 245, 249);

    public TruckManagerGUI() {

        vozniPark = new VozniPark();

        setTitle("TruckManager - Upravljanje voznim parkom");
        setSize(1100, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(tamnoPlava);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel naslov = new JLabel("TRUCK MANAGER");
        naslov.setForeground(Color.WHITE);
        naslov.setFont(new Font("Arial", Font.BOLD, 27));

        JLabel podnaslov = new JLabel(
            "Sistem za upravljanje voznim parkom"
        );
        podnaslov.setForeground(new Color(205, 215, 225));

        JPanel tekst = new JPanel(new GridLayout(2, 1));
        tekst.setOpaque(false);
        tekst.add(naslov);
        tekst.add(podnaslov);

        header.add(tekst, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);


        JPanel navigacija = new JPanel();
        navigacija.setBackground(tamnoPlava);
        navigacija.setPreferredSize(new Dimension(200, 0));
        navigacija.setLayout(new GridLayout(13, 1, 5, 10));
        navigacija.setBorder(
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        );

        JButton pregledKamiona = napraviDugme("Pregled kamiona");
        JButton dodajKamion = napraviDugme("Dodaj kamion");
        JButton izmeniKamion = napraviDugme("Izmeni kamion");
        JButton obrisiKamion = napraviDugme("Obriši kamion");

        JButton pregledVozaca = napraviDugme("Pregled vozača");
        JButton dodajVozaca = napraviDugme("Dodaj vozača");
        JButton izmeniVozaca = napraviDugme("Izmeni vozača");
        JButton obrisiVozaca = napraviDugme("Obriši vozača");

        JButton pregledPrikolica = napraviDugme("Pregled prikolica");
        JButton dodajPrikolicu = napraviDugme("Dodaj prikolicu");
        JButton obrisiPrikolicu = napraviDugme("Obriši prikolicu");
        JButton promeniStatus = napraviDugme("Promeni status");

        JButton izlaz = napraviDugme("Izlaz");

        navigacija.add(pregledKamiona);
        navigacija.add(dodajKamion);
        navigacija.add(izmeniKamion);
        navigacija.add(obrisiKamion);

        navigacija.add(pregledVozaca);
        navigacija.add(dodajVozaca);
        navigacija.add(izmeniVozaca);
        navigacija.add(obrisiVozaca);

        navigacija.add(pregledPrikolica);
        navigacija.add(dodajPrikolicu);
        navigacija.add(obrisiPrikolicu);
        navigacija.add(promeniStatus);

        navigacija.add(izlaz);

        add(navigacija, BorderLayout.WEST);


        JPanel centar = new JPanel(new BorderLayout(10, 15));
        centar.setBackground(svetlaPozadina);
        centar.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        naslovTabele = new JLabel("Evidencija kamiona");
        naslovTabele.setFont(new Font("Arial", Font.BOLD, 22));
        naslovTabele.setForeground(tamnoPlava);

        brojStavki = new JLabel();
        brojStavki.setFont(new Font("Arial", Font.BOLD, 14));
        brojStavki.setForeground(tamnoPlava);

        JPanel gornjiDeo = new JPanel(new BorderLayout());
        gornjiDeo.setOpaque(false);
        gornjiDeo.add(naslovTabele, BorderLayout.WEST);
        gornjiDeo.add(brojStavki, BorderLayout.EAST);

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(model);
        tabela.setRowHeight(35);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        tabela.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        tabela.getTableHeader().setBackground(tamnoPlava);
        tabela.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tabela);

        centar.add(gornjiDeo, BorderLayout.NORTH);
        centar.add(scroll, BorderLayout.CENTER);

        add(centar, BorderLayout.CENTER);

        // DOGADJAJI ZA DUGMAD

        pregledKamiona.addActionListener(e -> prikaziKamione());
        dodajKamion.addActionListener(e -> dodajKamion());
        izmeniKamion.addActionListener(e -> izmeniKamion());
        obrisiKamion.addActionListener(e -> obrisiKamion());

        pregledVozaca.addActionListener(e -> prikaziVozace());
        dodajVozaca.addActionListener(e -> dodajVozaca());
        izmeniVozaca.addActionListener(e -> izmeniVozaca());
        obrisiVozaca.addActionListener(e -> obrisiVozaca());

        pregledPrikolica.addActionListener(e -> prikaziPrikolice());
        dodajPrikolicu.addActionListener(e -> dodajPrikolicu());
        obrisiPrikolicu.addActionListener(e -> obrisiPrikolicu());
        promeniStatus.addActionListener(e -> promeniStatusPrikolice());

        izlaz.addActionListener(e -> System.exit(0));

        prikaziKamione();
    }


    private JButton napraviDugme(String tekst) {

        JButton dugme = new JButton(tekst);
        dugme.setFont(new Font("Arial", Font.BOLD, 12));
        dugme.setBackground(narandzasta);
        dugme.setForeground(Color.WHITE);
        dugme.setFocusPainted(false);
        dugme.setBorderPainted(false);
        dugme.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return dugme;
    }


    private void prikaziKamione() {

        prikazVozaca = false;
        prikazPrikolica = false;

        naslovTabele.setText("Evidencija kamiona");

        model.setColumnIdentifiers(new String[] {
            "Marka", "Model", "Godište",
            "Registracija", "Kilometraža",
            "Tip", "Nosivost / Prikolica"
        });

        model.setRowCount(0);

        for (Kamion k : vozniPark.getKamioni()) {

            String tip;
            String dodatno;

            if (k instanceof TeretniKamion) {
                tip = "Teretni";
                dodatno = ((TeretniKamion) k).getNosivost() + " t";
            } else if (k instanceof KamionSaPrikolicom) {
                tip = "Sa prikolicom";
                dodatno = ((KamionSaPrikolicom) k)
                    .getDuzinaPrikolice() + " m";
            } else {
                tip = "Standardni";
                dodatno = "-";
            }

            model.addRow(new Object[] {
                k.getMarka(), k.getModel(), k.getGodiste(),
                k.getRegistracija(), k.getKilometraza(),
                tip, dodatno
            });
        }

        brojStavki.setText(
            "Ukupno kamiona: " + vozniPark.brojKamiona()
        );
    }


    private void dodajKamion() {

        JTextField marka = new JTextField();
        JTextField modelKamiona = new JTextField();
        JTextField godiste = new JTextField();
        JTextField registracija = new JTextField();
        JTextField kilometraza = new JTextField();
        JTextField dodatno = new JTextField();

        String[] tipovi = {
            "Teretni kamion", "Kamion sa prikolicom"
        };

        JComboBox<String> tip = new JComboBox<>(tipovi);

        Object[] polja = {
            "Marka:", marka,
            "Model:", modelKamiona,
            "Godište:", godiste,
            "Registracija:", registracija,
            "Kilometraža:", kilometraza,
            "Tip kamiona:", tip,
            "Nosivost (t) / dužina prikolice (m):", dodatno
        };

        int rezultat = JOptionPane.showConfirmDialog(
            this, polja, "Dodavanje kamiona",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (rezultat == JOptionPane.OK_OPTION) {

            try {
                String m = marka.getText().trim();
                String mod = modelKamiona.getText().trim();
                String reg = registracija.getText().trim();

                if (m.isEmpty() || mod.isEmpty() || reg.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Popunite sva tekstualna polja!"
                    );
                }

                int god = Integer.parseInt(godiste.getText().trim());
                double km = Double.parseDouble(
                    kilometraza.getText().trim()
                );
                double vrednost = Double.parseDouble(
                    dodatno.getText().trim()
                );

                proveriPodatke(god, km, vrednost);

                if (postojiRegistracija(reg, -1)) {
                    throw new IllegalArgumentException(
                        "Ova registracija već postoji!"
                    );
                }

                Kamion novi;

                if (tip.getSelectedIndex() == 0) {
                    novi = new TeretniKamion(
                        m, mod, god, reg, km, vrednost
                    );
                } else {
                    novi = new KamionSaPrikolicom(
                        m, mod, god, reg, km, vrednost
                    );
                }

                vozniPark.dodajKamion(novi);
                prikaziKamione();

                JOptionPane.showMessageDialog(
                    this, "Kamion je uspešno dodat!"
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Unesite ispravne brojeve!"
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this, ex.getMessage()
                );
            }
        }
    }


    private void izmeniKamion() {

        if (prikazVozaca || prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled kamiona!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite kamion iz tabele!"
            );
            return;
        }

        int indeks = tabela.convertRowIndexToModel(red);
        Kamion k = vozniPark.getKamioni().get(indeks);

        JTextField marka = new JTextField(k.getMarka());
        JTextField mod = new JTextField(k.getModel());
        JTextField godiste = new JTextField(
            String.valueOf(k.getGodiste())
        );
        JTextField registracija = new JTextField(
            k.getRegistracija()
        );
        JTextField kilometraza = new JTextField(
            String.valueOf(k.getKilometraza())
        );
        JTextField dodatno = new JTextField();

        if (k instanceof TeretniKamion) {
            dodatno.setText(String.valueOf(
                ((TeretniKamion) k).getNosivost()
            ));
        } else if (k instanceof KamionSaPrikolicom) {
            dodatno.setText(String.valueOf(
                ((KamionSaPrikolicom) k).getDuzinaPrikolice()
            ));
        }

        Object[] polja = {
            "Marka:", marka,
            "Model:", mod,
            "Godište:", godiste,
            "Registracija:", registracija,
            "Kilometraža:", kilometraza,
            k instanceof TeretniKamion
                ? "Nosivost (t):" : "Dužina prikolice (m):",
            dodatno
        };

        int rezultat = JOptionPane.showConfirmDialog(
            this, polja, "Izmena kamiona",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (rezultat == JOptionPane.OK_OPTION) {

            try {
                String m = marka.getText().trim();
                String mo = mod.getText().trim();
                String reg = registracija.getText().trim();

                if (m.isEmpty() || mo.isEmpty() || reg.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Popunite sva polja!"
                    );
                }

                int god = Integer.parseInt(godiste.getText().trim());
                double km = Double.parseDouble(
                    kilometraza.getText().trim()
                );
                double vrednost = Double.parseDouble(
                    dodatno.getText().trim()
                );

                proveriPodatke(god, km, vrednost);

                if (postojiRegistracija(reg, indeks)) {
                    throw new IllegalArgumentException(
                        "Ova registracija već postoji!"
                    );
                }

                k.setMarka(m);
                k.setModel(mo);
                k.setGodiste(god);
                k.setRegistracija(reg);
                k.setKilometraza(km);

                if (k instanceof TeretniKamion) {
                    ((TeretniKamion) k).setNosivost(vrednost);
                } else if (k instanceof KamionSaPrikolicom) {
                    ((KamionSaPrikolicom) k)
                        .setDuzinaPrikolice(vrednost);
                }

                prikaziKamione();

                JOptionPane.showMessageDialog(
                    this, "Podaci su uspešno izmenjeni!"
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Unesite ispravne brojeve!"
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this, ex.getMessage()
                );
            }
        }
    }


    private void obrisiKamion() {

        if (prikazVozaca || prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled kamiona!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite kamion iz tabele!"
            );
            return;
        }

        Object[] opcije = {"Da", "Ne"};

        int potvrda = JOptionPane.showOptionDialog(
            this,
            "Da li želite da obrišete kamion?",
            "Potvrda",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcije,
            opcije[1]
        );

        if (potvrda == 0) {
            vozniPark.obrisiKamion(
                tabela.convertRowIndexToModel(red)
            );
            prikaziKamione();
        }
    }


    private void prikaziVozace() {

        prikazVozaca = true;
        prikazPrikolica = false;

        naslovTabele.setText("Evidencija vozača");

        model.setColumnIdentifiers(new String[] {
            "Ime", "Prezime", "Broj dozvole",
            "Godine iskustva"
        });

        model.setRowCount(0);

        for (Vozac v : vozniPark.getVozaci()) {
            model.addRow(new Object[] {
                v.getIme(),
                v.getPrezime(),
                v.getBrojDozvole(),
                v.getGodineIskustva()
            });
        }

        brojStavki.setText(
            "Ukupno vozača: " + vozniPark.brojVozaca()
        );
    }


    private void dodajVozaca() {

        JTextField ime = new JTextField();
        JTextField prezime = new JTextField();
        JTextField dozvola = new JTextField();
        JTextField iskustvo = new JTextField();

        Object[] polja = {
            "Ime:", ime,
            "Prezime:", prezime,
            "Broj vozačke dozvole:", dozvola,
            "Godine iskustva:", iskustvo
        };

        int rezultat = JOptionPane.showConfirmDialog(
            this, polja, "Dodavanje vozača",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (rezultat == JOptionPane.OK_OPTION) {

            try {
                String i = ime.getText().trim();
                String p = prezime.getText().trim();
                String d = dozvola.getText().trim();

                if (i.isEmpty() || p.isEmpty() || d.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Popunite sva polja!"
                    );
                }

                int god = Integer.parseInt(
                    iskustvo.getText().trim()
                );

                if (god < 0) {
                    throw new IllegalArgumentException(
                        "Godine iskustva ne mogu biti negativne!"
                    );
                }

                if (postojiDozvola(d, -1)) {
                    throw new IllegalArgumentException(
                        "Ovaj broj dozvole već postoji!"
                    );
                }

                Vozac novi = new Vozac(i, p, d, god);

                vozniPark.dodajVozaca(novi);
                prikaziVozace();

                JOptionPane.showMessageDialog(
                    this, "Vozač je uspešno dodat!"
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Godine iskustva moraju biti broj!"
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this, ex.getMessage()
                );
            }
        }
    }


    private void izmeniVozaca() {

        if (!prikazVozaca || prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled vozača!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite vozača iz tabele!"
            );
            return;
        }

        int indeks = tabela.convertRowIndexToModel(red);
        Vozac v = vozniPark.getVozaci().get(indeks);

        JTextField ime = new JTextField(v.getIme());
        JTextField prezime = new JTextField(v.getPrezime());
        JTextField dozvola = new JTextField(v.getBrojDozvole());
        JTextField iskustvo = new JTextField(
            String.valueOf(v.getGodineIskustva())
        );

        Object[] polja = {
            "Ime:", ime,
            "Prezime:", prezime,
            "Broj vozačke dozvole:", dozvola,
            "Godine iskustva:", iskustvo
        };

        int rezultat = JOptionPane.showConfirmDialog(
            this, polja, "Izmena vozača",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (rezultat == JOptionPane.OK_OPTION) {

            try {
                String i = ime.getText().trim();
                String p = prezime.getText().trim();
                String d = dozvola.getText().trim();

                if (i.isEmpty() || p.isEmpty() || d.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Popunite sva polja!"
                    );
                }

                int god = Integer.parseInt(
                    iskustvo.getText().trim()
                );

                if (god < 0) {
                    throw new IllegalArgumentException(
                        "Godine iskustva ne mogu biti negativne!"
                    );
                }

                if (postojiDozvola(d, indeks)) {
                    throw new IllegalArgumentException(
                        "Ovaj broj dozvole već postoji!"
                    );
                }

                v.setIme(i);
                v.setPrezime(p);
                v.setBrojDozvole(d);
                v.setGodineIskustva(god);

                prikaziVozace();

                JOptionPane.showMessageDialog(
                    this, "Podaci o vozaču su izmenjeni!"
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Godine iskustva moraju biti broj!"
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this, ex.getMessage()
                );
            }
        }
    }


    private boolean postojiDozvola(
        String dozvola, int izuzetiIndeks
    ) {

        for (int i = 0; i < vozniPark.getVozaci().size(); i++) {

            if (i != izuzetiIndeks &&
                vozniPark.getVozaci().get(i)
                .getBrojDozvole().equalsIgnoreCase(dozvola)) {
                return true;
            }
        }

        return false;
    }


    private void obrisiVozaca() {

        if (!prikazVozaca || prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled vozača!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite vozača iz tabele!"
            );
            return;
        }

        Object[] opcije = {"Da", "Ne"};

        int potvrda = JOptionPane.showOptionDialog(
            this,
            "Da li želite da obrišete vozača?",
            "Potvrda",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcije,
            opcije[1]
        );

        if (potvrda == JOptionPane.YES_OPTION) {
            vozniPark.obrisiVozaca(
                tabela.convertRowIndexToModel(red)
            );
            prikaziVozace();
        }
    }


    private void proveriPodatke(
        int god, double km, double vrednost
    ) {

        if (god < 1900 || god > 2100) {
            throw new IllegalArgumentException(
                "Godište mora biti između 1900. i 2100."
            );
        }

        if (km < 0) {
            throw new IllegalArgumentException(
                "Kilometraža ne može biti negativna!"
            );
        }

        if (vrednost <= 0) {
            throw new IllegalArgumentException(
                "Nosivost i dužina prikolice moraju biti veće od nule!"
            );
        }
    }


    private boolean postojiRegistracija(
        String registracija, int izuzetiIndeks
    ) {

        for (int i = 0; i < vozniPark.getKamioni().size(); i++) {

            if (i != izuzetiIndeks &&
                vozniPark.getKamioni().get(i)
                .getRegistracija().equalsIgnoreCase(registracija)) {
                return true;
            }
        }

        return false;
    }


    private void prikaziPrikolice() {

        prikazVozaca = false;
        prikazPrikolica = true;

        naslovTabele.setText("Evidencija prikolica");

        model.setColumnIdentifiers(new String[] {
            "Oznaka", "Registracija", "Dužina (m)",
            "Nosivost (t)", "Status"
        });

        model.setRowCount(0);

        for (Prikolica p : vozniPark.getPrikolice()) {

            model.addRow(new Object[] {
                p.getOznaka(),
                p.getRegistracija(),
                p.getDuzina(),
                p.getNosivost(),
                p.isSlobodna() ? "Slobodna" : "Zauzeta"
            });
        }

        brojStavki.setText(
            "Ukupno prikolica: " + vozniPark.brojPrikolica()
        );
    }


    private void dodajPrikolicu() {

        JTextField oznaka = new JTextField();
        JTextField registracija = new JTextField();
        JTextField duzina = new JTextField();
        JTextField nosivost = new JTextField();

        Object[] polja = {
            "Oznaka prikolice:", oznaka,
            "Registracija:", registracija,
            "Dužina (m):", duzina,
            "Nosivost (t):", nosivost
        };

        int rezultat = JOptionPane.showConfirmDialog(
            this, polja, "Dodavanje prikolice",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (rezultat == JOptionPane.OK_OPTION) {

            try {

                String o = oznaka.getText().trim();
                String r = registracija.getText().trim();

                if (o.isEmpty() || r.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Popunite sva polja!"
                    );
                }

                double d = Double.parseDouble(duzina.getText().trim());
                double n = Double.parseDouble(nosivost.getText().trim());

                if (d <= 0 || n <= 0) {
                    throw new IllegalArgumentException(
                        "Dužina i nosivost moraju biti veće od nule!"
                    );
                }

                for (Prikolica p : vozniPark.getPrikolice()) {

                    if (p.getOznaka().equalsIgnoreCase(o) ||
                        p.getRegistracija().equalsIgnoreCase(r)) {

                        throw new IllegalArgumentException(
                            "Oznaka ili registracija već postoji!"
                        );
                    }
                }

                Prikolica nova = new Prikolica(o, r, d, n);

                vozniPark.dodajPrikolicu(nova);
                prikaziPrikolice();

                JOptionPane.showMessageDialog(
                    this, "Prikolica je uspešno dodata!"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this, "Unesite ispravne brojeve!"
                );

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                    this, ex.getMessage()
                );
            }
        }
    }


    private void obrisiPrikolicu() {

        if (!prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled prikolica!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite prikolicu iz tabele!"
            );
            return;
        }

        int indeks = tabela.convertRowIndexToModel(red);

        Prikolica p = vozniPark.getPrikolice().get(indeks);

        if (!p.isSlobodna()) {
            JOptionPane.showMessageDialog(
                this,
                "Ne možete obrisati prikolicu koja je zauzeta!"
            );
            return;
        }

        int potvrda = JOptionPane.showConfirmDialog(
            this,
            "Da li želite da obrišete izabranu prikolicu?",
            "Potvrda brisanja",
            JOptionPane.YES_NO_OPTION
        );

        if (potvrda == JOptionPane.YES_OPTION) {

            vozniPark.obrisiPrikolicu(indeks);
            prikaziPrikolice();
        }
    }


    private void promeniStatusPrikolice() {

        if (!prikazPrikolica) {
            JOptionPane.showMessageDialog(
                this, "Prvo otvorite pregled prikolica!"
            );
            return;
        }

        int red = tabela.getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(
                this, "Izaberite prikolicu iz tabele!"
            );
            return;
        }

        int indeks = tabela.convertRowIndexToModel(red);

        Prikolica p = vozniPark.getPrikolice().get(indeks);

        if (p.isSlobodna()) {
            p.koristiSe();
        } else {
            p.oslobodi();
        }

        prikaziPrikolice();
    }
}

