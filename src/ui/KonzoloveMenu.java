package ui;

import model.Jedlo;
import service.KatalogJedal;

import java.util.List;


public class KonzoloveMenu {
    private final KatalogJedal katalog;
    private final VstupValidator vstup;

    public KonzoloveMenu(KatalogJedal katalog, VstupValidator vstup) {
        this.katalog = katalog;
        this.vstup = vstup;
    }

    public void spust() {
        while (true) {
            System.out.println();
            System.out.println("1 - Vypisat vsetky jedla");
            System.out.println("2 - Hladat podla nazvu");
            System.out.println("3 - Filtrovat podla kategorie");
            System.out.println("4 - Pridat vlastne jedlo");
            System.out.println("5 - Odstranit vlastne jedlo");
            System.out.println("0 - Skoncit");

            int volba = vstup.cisloVRozsahu("Volba: ", 0, 5);
            switch (volba) {
                case 1 -> vypisJedla(katalog.vsetkyJedla());
                case 2 -> {
                    String dotaz = vstup.text("Hladany nazov: ");
                    vypisJedla(katalog.hladaj(dotaz));
                }
                case 3 -> {
                    System.out.println("Kategorie: " + String.join(", ", katalog.kategorie()));
                    String kategoria = vstup.text("Kategoria: ");
                    vypisJedla(katalog.podlaKategorie(kategoria));
                }
                case 4 -> pridajJedlo();
                case 5 -> {
                    String nazov = vstup.text("Nazov jedla na odstranenie: ");
                    if (katalog.odstranJedlo(nazov)) {
                        System.out.println("Jedlo bolo odstranene.");
                    } else {
                        System.out.println("Vlastne jedlo s takym nazvom sa nenaslo.");
                    }
                }
                case 0 -> {
                    System.out.println("Dovidenia.");
                    return;
                }
            }
        }
    }

    private void vypisJedla(List<Jedlo> jedla) {
        if (jedla.isEmpty()) {
            System.out.println("Ziadne jedla sa nenasli.");
            return;
        }
        for (Jedlo j : jedla) {
            System.out.printf("%-35s | %-28s | %6.1f kcal | B %5.1f | T %5.1f | U %5.1f%n",
                    j.nazov(), j.kategoria(), j.kcal(), j.bielkoviny(), j.tuky(), j.uhlohydraty());
        }
        System.out.println("Celkom: " + jedla.size());
    }

    private void pridajJedlo() {
        String nazov = vstup.text("Nazov: ");
        String kategoria = vstup.text("Kategoria: ");
        double kcal = vstup.desatinneCislo("kcal na 100 g: ");
        double bielkoviny = vstup.desatinneCislo("Bielkoviny (g): ");
        double tuky = vstup.desatinneCislo("Tuky (g): ");
        double uhlohydraty = vstup.desatinneCislo("Uhlohydraty (g): ");
        double vlaknina = vstup.desatinneCislo("Vlaknina (g): ");
        double cukry = vstup.desatinneCislo("Cukry (g): ");
        double sol = vstup.desatinneCislo("Sol (g): ");

        Jedlo nove = new Jedlo(nazov, kategoria, kcal, bielkoviny, tuky, uhlohydraty, vlaknina, cukry, sol);
        if (katalog.pridajJedlo(nove)) {
            System.out.println("Jedlo bolo pridane.");
        } else {
            System.out.println("Jedlo s takym nazvom uz existuje.");
        }
    }
}
