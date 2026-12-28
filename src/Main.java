import io.JsonSuborManager;
import model.Jedlo;
import java.util.List;


// testovanie načítania jedál z JSON súboru
public class Main {
    public static void main(String[] args) {
        List<Jedlo> jedla = new JsonSuborManager().nacitajJedla(JsonSuborManager.KATALOG);
        System.out.println("Načítaných jedál: " + jedla.size());
        System.out.printf("Vybrate jedlo: %s\n" +
                "Kategoria: %s\n" +
                "kcal: %.2f\n"+
                "bielkoviny: %.2f\n" +
                "tuky: %.2f\n" +
                "uhlohydrády: %.2f\n" +
                "vlaknina: %.2f\n" +
                "cukry: %.2f\n" +
                "sol: %.2f\n",jedla.getFirst().nazov(),jedla.getFirst().kategoria(),jedla.getFirst().kcal(),jedla.getFirst().bielkoviny(),jedla.getFirst().tuky(),jedla.getFirst().uhlohydraty(),jedla.getFirst().vlaknina(),jedla.getFirst().cukry(),jedla.getFirst().sol());
    }
}
