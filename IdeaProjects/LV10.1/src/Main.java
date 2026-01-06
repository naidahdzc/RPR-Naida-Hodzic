import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static List<Integer> brojevi;

    public static void main(String[] args) {
        brojevi = new ArrayList<Integer>();

        Random random = new Random();
        int velicina = 100_000_000;


        for (int i = 0; i < velicina; i++) {
            brojevi.add(random.nextInt(0, 1_000_001));
        }

        int index = random.nextInt(0, brojevi.size());
        int trazeniBroj = brojevi.get(index);
        System.out.println("Traženi broj: " + trazeniBroj);

        int brojNiti = 16;
        List<PretragaNit> niti = new ArrayList<>();

        for (int i = 0; i < brojNiti; i++) {
            Integer pocetak = i * brojevi.size() / brojNiti;
            Integer kraj = (i + 1) * brojevi.size() / brojNiti;
            PretragaNit nit = new PretragaNit(pocetak, kraj, trazeniBroj);
            niti.add(nit);
            nit.start();
        }
    }
}
