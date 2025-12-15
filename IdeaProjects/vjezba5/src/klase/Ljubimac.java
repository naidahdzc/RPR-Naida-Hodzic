package klase;

import java.time.LocalDate;

public abstract class Ljubimac implements Objekat {
    protected String ime;
    protected LocalDate datumRodjenja;
    protected String zdravstvenoStanje;

    public Ljubimac(String ime, LocalDate datumRodjenja, String zdravstvenoStanje) {
        this.ime = ime;
        this.datumRodjenja = datumRodjenja;
        this.zdravstvenoStanje = zdravstvenoStanje;
    }

    public abstract String PrikaziInformacije();
}
