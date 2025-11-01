package Klase;

import Izuzeci.PremladStudentException;
import Izuzeci.StudentBuducnostException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        boolean uspjesanUnos = false;
        Student student = null;

        while (!uspjesanUnos) {
            try {
                LocalDate datumDate = LocalDate.of(2001, 3, 25); // dan, mjesec, godina

                student = new Student(
                        "Naida",
                        "Hodžić",
                        datumDate,
                        "IB1234",
                        Odsjek.RI,
                        2,
                        new ArrayList<>()
                );

                uspjesanUnos = true;

            } catch (PremladStudentException e) {
                System.out.println(e.getMessage());
                return;
            } catch (StudentBuducnostException e) {
                System.out.println(e.getMessage());
                System.out.println("Molimo ponovite unos datuma rođenja!");
            } catch (Exception e) {
                System.out.println("Greška pri kreiranju studenta!");
            }
        }

        List<Integer> ocjeneList = Arrays.asList(8, 9, 10, 7, 6);

        student.setOcjene(ocjeneList);

        System.out.println("Unos studenta uspješan!");
        System.out.println(student);
    }
}
