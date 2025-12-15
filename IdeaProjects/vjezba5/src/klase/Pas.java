package klase;

import java.time.LocalDate;

public class Pas extends Ljubimac {
    private vrstaPsa vrsta;

    public Pas(String ime, LocalDate datumRodjenja, String zdravstvenoStanje, vrstaPsa vrsta) {
        super(ime, datumRodjenja, zdravstvenoStanje);
        this.vrsta = vrsta;
    }

    @Override
    public String PrikaziInformacije() {
        return "Pas: " + vrsta;
    }

    public vrstaPsa getVrsta() {
        return vrsta;
    }
}