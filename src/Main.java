import io.JsonSuborManager;
import model.Jedlo;
import java.util.List;


// testovanie načítania jedál z JSON súboru
public class Main {
    public static void main(String[] args) {
        List<Jedlo> jedla = new JsonSuborManager().nacitajJedla(JsonSuborManager.KATALOG);
        System.out.println("Načítaných jedál: " + jedla.size());
        System.out.println(jedla.getFirst());
    }
}
