# TruckManager

## Opis projekta

TruckManager je Java desktop aplikacija namenjena za evidenciju i upravljanje voznim parkom. Aplikacija omogućava pregled i upravljanje podacima o kamionima, vozačima i prikolicama.

Projekat je izrađen u programskom jeziku Java, uz korišćenje Swing biblioteke za izradu grafičkog korisničkog interfejsa.

## Funkcionalnosti

- Evidencija kamiona i prikaz njihovih podataka.
- Dodavanje i brisanje kamiona.
- Razlikovanje teretnih kamiona i kamiona sa prikolicom.
- Evidencija vozača.
- Dodavanje i brisanje vozača.
- Evidencija prikolica.
- Praćenje statusa prikolica (slobodna/zauzeta).
- Grafički korisnički interfejs za jednostavnije korišćenje aplikacije.

## Korišćene tehnologije

- Java
- Java Swing
- ArrayList kolekcije
- Objektno-orijentisano programiranje (OOP)
- Eclipse IDE

## Struktura projekta

Projekat sadrži sledeće glavne klase:

- `Kamion` – osnovna klasa koja sadrži zajedničke podatke o kamionima.
- `TeretniKamion` – izvedena klasa koja predstavlja teretni kamion.
- `KamionSaPrikolicom` – izvedena klasa koja predstavlja kamion sa prikolicom.
- `Vozac` – klasa koja sadrži podatke o vozačima.
- `Prikolica` – klasa koja sadrži podatke o prikolicama i njihovom statusu.
- `VozniPark` – klasa za upravljanje listama kamiona, vozača i prikolica.
- `TruckManagerGUI` – klasa zadužena za grafički korisnički interfejs.

## Pokretanje aplikacije

1. Preuzeti ili klonirati repozitorijum.
2. Otvoriti projekat u Eclipse IDE-u.
3. Podesiti odgovarajuće Java okruženje.
4. Pokrenuti glavnu klasu projekta (`Main`, ukoliko se ona koristi za pokretanje aplikacije).

## Cilj projekta

Cilj projekta je primena osnovnih principa objektno-orijentisanog programiranja kroz praktičan primer aplikacije za upravljanje voznim parkom, uključujući enkapsulaciju, nasleđivanje i polimorfizam.
