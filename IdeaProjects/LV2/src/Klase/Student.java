package Klase;

import Izuzeci.DjeljenjeSNulomException;
import Izuzeci.PremladStudentException;
import Izuzeci.StudentBuducnostException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Student {
    String ime, prezime, brojIndeksa;
    Odsjek odsjek;
    LocalDate datumRodjenja;
    Integer godinaStudija;
    List<Integer> ocjene;


    public void setIme(String ime) { this.ime = ime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public void setBrojIndeksa(String brojIndeksa) { this.brojIndeksa = brojIndeksa; }
    public void setOdsjek(Odsjek odsjek) { this.odsjek = odsjek; }

    public void setDatumRodjenja(LocalDate datumRodjenja)
            throws StudentBuducnostException, PremladStudentException {
        LocalDate today = LocalDate.now();
        if (datumRodjenja.isEqual(today) || datumRodjenja.isAfter(today))
            throw new StudentBuducnostException("Datum rođenja ne može biti u budućnosti!");
        else if (today.getYear() - datumRodjenja.getYear() < 16)
            throw new PremladStudentException("Student ne može biti mlađi od 16 godina!");
        this.datumRodjenja = datumRodjenja;
    }

    public void setGodinaStudija(Integer godinaStudija) {
        if (this.odsjek != Odsjek.RS && godinaStudija > 0 && godinaStudija < 6)
            this.godinaStudija = godinaStudija;
        else if (this.odsjek == Odsjek.RS && godinaStudija > 0 && godinaStudija <= 2)
            this.godinaStudija = godinaStudija;
    }

    public void setOcjene(List<Integer> ocjene) { this.ocjene = ocjene; }


    public Student(String ime, String prezime, LocalDate datumRodjenja,
                   String brojIndeksa, Odsjek odsjek, Integer godinaStudija,
                   List<Integer> ocjene)
            throws StudentBuducnostException, PremladStudentException {
        setIme(ime);
        setPrezime(prezime);
        setBrojIndeksa(brojIndeksa);
        setOdsjek(odsjek);
        setDatumRodjenja(datumRodjenja);
        setGodinaStudija(godinaStudija);
        setOcjene(new ArrayList<>(ocjene));
    }


    public Double Prosjek() throws DjeljenjeSNulomException {
        if (ocjene == null || ocjene.isEmpty()) {
            throw new DjeljenjeSNulomException("Student nema nijednu unesenu ocjenu!");
        }
        double sum = 0;
        for (Integer ocjena : ocjene) {
            sum += ocjena;
        }
        return sum / ocjene.size();
    }

    @Override
    public String toString() {
        try {
            Double prosjek = Prosjek();
            return "Student: " + ime + " " + prezime + ", broj indeksa: " + brojIndeksa +
                    ", odsjek: " + odsjek + ", prosjek: " + String.format("%.2f", prosjek);
        } catch (DjeljenjeSNulomException e) {
            System.out.println(e.getMessage() + " Nije moguće ispisati podatke.");
            return "";
        } catch (Exception e) {
            return "";
        }
    }
}
