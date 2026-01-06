import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class Main {
    public static List<Integer> brojevi;

    public static void main(String[] args) {
        int velicina = 200;
        brojevi = new ArrayList<>();
        Random random = new Random();


        for (int i = 0; i < velicina; i++) {
            brojevi.add(random.nextInt(0, 1000));
        }

        System.out.println("Prije sortiranja: " + brojevi);

        int brojNiti = 50;
        AtomicBoolean zamjena = new AtomicBoolean(true);
        List<SortiranjeNit> niti = new ArrayList<>();


        for (int i = 0; i < brojNiti; i++) {
            SortiranjeNit nit = new SortiranjeNit(zamjena);
            niti.add(nit);
            nit.start();
        }

        for (SortiranjeNit nit : niti) {
            try {
                nit.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Poslije sortiranja: " + brojevi);
    }
}
