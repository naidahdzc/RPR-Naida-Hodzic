
import java.util.ArrayList;
import java.util.List;


public abstract class Biljka {
    protected String latinskiNaziv;
    protected String zemljaPorijekla;
    protected Double koeficijentZdravlja;
    protected List<nutritivnaVrijednost> nutritivneVrijednostiList;

    public void dodajNutritivnuVrijednost(String naziv, double kalorije) {

        nutritivneVrijednostiList.add(new nutritivnaVrijednost(naziv, kalorije));
    }

    public Biljka(String latinskiNaziv, String zemljaPorijekla, Double koefZdravlja) {
        this.latinskiNaziv = latinskiNaziv;
        this.zemljaPorijekla = zemljaPorijekla;
        this.koeficijentZdravlja=koefZdravlja;
        this.nutritivneVrijednostiList = new ArrayList<>();
    }
    public double DajBrojKalorija() {
        double ukupno = 0;
        for (nutritivnaVrijednost n : nutritivneVrijednostiList)
            ukupno += n.getKolicina();

        if (ukupno<0) throw new BrojKalorijaException("Broj kalorija ne moze biti negativan!");
        return ukupno;
    }
    public abstract boolean Zdravlje();
}
