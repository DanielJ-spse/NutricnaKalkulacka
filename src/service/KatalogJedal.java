package service;

import io.JsonSuborManager;
import model.Jedlo;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Sprava katalogu jedal (zakladne + vlastne).
 * Main katalog (122 jedal) sa nikdy neprepisuje - nove jedla idu do vlastne_jedla.json.
 */
public class KatalogJedal {

    private final JsonSuborManager suborManager;
    private final List<Jedlo> zakladne;
    private final List<Jedlo> vlastne;

    public KatalogJedal(JsonSuborManager suborManager) {
        this.suborManager = suborManager;
        this.zakladne = new ArrayList<>(suborManager.nacitajJedla(JsonSuborManager.KATALOG));
        this.vlastne = new ArrayList<>(suborManager.nacitajJedla(JsonSuborManager.VLASTNE_JEDLA));
    }

    /** Vsetky jedla (zakladne + vlastne), zoradene podla nazvu. */
    public List<Jedlo> vsetkyJedla() {
        List<Jedlo> vsetky = new ArrayList<>(zakladne);
        vsetky.addAll(vlastne);
        vsetky.sort(Comparator.comparing(Jedlo::nazov));
        return vsetky;
    }

    /** Vyhladavanie podla nazvu, bez ohladu na velke pismena a diakritiku. */
    public List<Jedlo> hladaj(String dotaz) {
        String kluc = bezDiakritiky(dotaz);
        return vsetkyJedla().stream()
                .filter(j -> bezDiakritiky(j.nazov()).contains(kluc))
                .toList();
    }

    /** Filter podla kategorie (bez ohladu na velke pismena). */
    public List<Jedlo> podlaKategorie(String kategoria) {
        return vsetkyJedla().stream()
                .filter(j -> j.kategoria().equalsIgnoreCase(kategoria))
                .toList();
    }

    /** Zoznam vsetkych kategorii v katalogu (na vypis v menu). */
    public List<String> kategorie() {
        return vsetkyJedla().stream()
                .map(Jedlo::kategoria)
                .distinct()
                .sorted()
                .toList();
    }

    /** Prida vlastne jedlo a ulozi ho do vlastne_jedla.json. Vrati false, ak uz existuje. */
    public boolean pridajJedlo(Jedlo jedlo) {
        if (najdiPodlaNazvu(jedlo.nazov()) != null) {
            return false;
        }
        vlastne.add(jedlo);
        suborManager.ulozJedla(JsonSuborManager.VLASTNE_JEDLA, vlastne);
        return true;
    }

    /** Odstrani len vlastne jedlo; zakladny katalog zostava nedotknuty. */
    public boolean odstranJedlo(String nazov) {
        boolean odstranene = vlastne.removeIf(j -> bezDiakritiky(j.nazov()).equals(bezDiakritiky(nazov)));
        if (odstranene) {
            suborManager.ulozJedla(JsonSuborManager.VLASTNE_JEDLA, vlastne);
        }
        return odstranene;
    }

    private Jedlo najdiPodlaNazvu(String nazov) {
        return vsetkyJedla().stream()
                .filter(j -> bezDiakritiky(j.nazov()).equals(bezDiakritiky(nazov)))
                .findFirst()
                .orElse(null);
    }

    /** "Bryndzove halusky" -> "bryndzove halusky" (vyhladavanie aj bez diakritiky). */
    private static String bezDiakritiky(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase(Locale.ROOT);
    }
}
