package io;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Jedlo;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Čítanie a zápis jedál z/do JSON súborov cez Gson.
 * Všetky cesty sú relatívne voči priečinku projektu.
 */
public class JsonSuborManager {

    public static final Path KATALOG = Path.of("data", "katalog_jedal.json");
    public static final Path VLASTNE_JEDLA = Path.of("data", "vlastne_jedla.json");

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type ZOZNAM_JEDIEL = new TypeToken<List<Jedlo>>() {}.getType();

    /** Načíta zoznam jedál; ak súbor chýba alebo je poškodený, vráti prázdny zoznam. */
    public List<Jedlo> nacitajJedla(Path cesta) {
        if (!Files.exists(cesta)) {
            System.out.println("Súbor sa nenašiel, vraciam prázdny zoznam: " + cesta);
            return new ArrayList<>();
        }
        try {
            String obsah = Files.readString(cesta, StandardCharsets.UTF_8);
            List<Jedlo> jedla = GSON.fromJson(obsah, ZOZNAM_JEDIEL);
            return jedla == null ? new ArrayList<>() : jedla;
        } catch (IOException | RuntimeException e) {
            System.out.println("Nepodarilo sa načítať " + cesta + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /** Uloží zoznam jedál do súboru (vytvorí chýbajúce priečinky). */
    public void ulozJedla(Path cesta, List<Jedlo> jedla) {
        try {
            Path adresar = cesta.getParent();
            if (adresar != null) {
                Files.createDirectories(adresar);
            }
            Files.writeString(cesta, GSON.toJson(jedla, ZOZNAM_JEDIEL), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Nepodarilo sa uložiť " + cesta + ": " + e.getMessage());
        }
    }
}
