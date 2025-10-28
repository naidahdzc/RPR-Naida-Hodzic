package Klase;

import Izuzeci.PremladStudentException;
import Izuzeci.StudentBuducnostException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean uspjesanUnos = false;
        Student student = null;

        while (!uspjesanUnos) {
            try {
                System.out.println("Datum rođenja (dd/mm/yyyy):");
                String datumString = scanner.nextLine();
                int godina = Integer.parseInt(datumString.substring(6));
                int mjesec = Integer.parseInt(datumString.substring(3, 5));
                int dan = Integer.parseInt(datumString.substring(0, 2));

                LocalDate datumDate = LocalDate.of(godina, mjesec, dan);

                student = new Student("Ime", "Prezime", datumDate,
                        "12345", Odsjek.RI, 2, new ArrayList<>());
                uspjesanUnos = true;

            } catch (PremladStudentException e) {
                System.out.println(e.getMessage());
                return;
            } catch (StudentBuducnostException e) {
                System.out.println(e.getMessage());
                System.out.println("Molimo ponovite unos datuma rođenja!");
            } catch (Exception e) {
                System.out.println("Greška u unosu, pokušajte ponovo!");
            }
        }

        System.out.println("Unesite ocjene studenta: (x,Y,...):");
        String ocjeneString = scanner.nextLine(); // npr. "6,6,8,8,10,10,9"
        String[] ocjeneArray = ocjeneString.split(",");
        List<Integer> ocjeneList = new ArrayList<>();
        for (String o : ocjeneArray) {
            try {
                ocjeneList.add(Integer.parseInt(o.trim()));
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos ocjene: " + o + " preskačem.");
            }
        }

        student.setOcjene(ocjeneList);

        System.out.println("Unos studenta uspjesan! " + student);
    }
}


