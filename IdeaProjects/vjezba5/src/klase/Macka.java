package klase;

import java.time.LocalDate;

public class Macka extends Ljubimac {
    private vrstaMacke vrsta;

    public Macka(String ime, LocalDate datumRodjenja, String zdravstvenoStanje, vrstaMacke vrsta) {
        super(ime, datumRodjenja, zdravstvenoStanje);
        this.vrsta = vrsta;
    }

    @Override
    public String PrikaziInformacije() {
        return "Mačka: " + vrsta;
    }

    public vrstaMacke getVrsta() {
        return vrsta;
    }
}