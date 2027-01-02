import io.JsonSuborManager;
import service.KatalogJedal;
import ui.KonzoloveMenu;
import ui.VstupValidator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        KatalogJedal katalog = new KatalogJedal(new JsonSuborManager());
        VstupValidator vstup = new VstupValidator(new Scanner(System.in));
        new KonzoloveMenu(katalog, vstup).spust();
    }
}
