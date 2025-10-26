import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner unos = new Scanner(System.in);
        List<Double> brojevi = new ArrayList<>();

        System.out.println("Unesite operaciju 'plus' za sabiranje ili 'podijeljeno' za dijeljenje:");
        String operacija = unos.nextLine();

        System.out.println("Unesite brojeve (unesite -400 za kraj):");

        while (true) {
            double broj = unos.nextDouble();
            if (broj == -400)
                break;
            brojevi.add(broj);
        }

        if (brojevi.size() < 2) {
            System.out.println("Morate unijeti najmanje dva broja!");
            return;
        }

        double rezultat = brojevi.get(0);

        try {
            if (operacija.equals("plus")) {
                for (int i = 1; i < brojevi.size(); i++) {
                    rezultat = Plus(rezultat, brojevi.get(i));
                }
            } else if (operacija.equals("podijeljeno")) {
                for (int i = 1; i < brojevi.size(); i++) {
                    rezultat = Podijeljeno(rezultat, brojevi.get(i));
                }
            }

            System.out.println("Konačni rezultat je: " + rezultat);

        } catch (Exception e) {
            System.out.println("Došlo je do greške: " + e.getMessage());
        }

        unos.close();
    }

    public static Double Plus(Double broj1, Double broj2) {
        return broj1 + broj2;
    }

    public static Double Podijeljeno(Double broj1, Double broj2) throws Exception {
        if (broj2 == 0)
            throw new Exception("Dijeljenje s nulom nije dozvoljeno!");
        Double rezultat = broj1 / broj2;
        rezultat = Math.round(rezultat * 100) / 100.0;
        return rezultat;
    }
}
