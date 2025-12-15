package klase;

import Izuzeci.ValidacijaVrsteException;

import java.util.ArrayList;
import java.util.List;

public class Veterinar implements Objekat {

    private String ime;
    private Specijalizacija specijalizacija;
    private List<Ljubimac> pregledi = new ArrayList<>();

    public Veterinar(String ime, Specijalizacija specijalizacija) {
        this.ime = ime;
        this.specijalizacija = specijalizacija;
    }

    public void PregledajLjubimca(Ljubimac ljubimac) throws ValidacijaVrsteException {
        if (specijalizacija == Specijalizacija.Psi && !(ljubimac instanceof Pas)) {
            throw new ValidacijaVrsteException("Veterinar specijaliziran za pse ne može pregledati mačku!");
        }
        if (specijalizacija == Specijalizacija.Macke && !(ljubimac instanceof Macka)) {
            throw new ValidacijaVrsteException("Veterinar specijaliziran za mačke ne može pregledati psa!");
        }
        pregledi.add(ljubimac);
    }

    public List<Ljubimac> getPregledi() {
        return pregledi;
    }

    @Override
    public String PrikaziInformacije() {
        return "Veterinar: " + ime;
    }
}