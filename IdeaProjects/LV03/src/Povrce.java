import java.util.List;

public class Povrce extends Biljka implements Informacije{
    public Povrce(String latinskiNaziv, String zemljaPorijekla, Double koefZdravlja) {
        super(latinskiNaziv, zemljaPorijekla, koefZdravlja );
    }

    @Override
    public boolean Zdravlje() {
        double kalorije=DajBrojKalorija();
        return kalorije<100 &&koeficijentZdravlja>0.5 && koeficijentZdravlja<0.7;
    }

    @Override
    public String toString() {
        return "Povrce{" +
                "latinskiNaziv='" + latinskiNaziv + '\'' +
                ", zemljaPorijekla='" + zemljaPorijekla + '\'' +
                ", koeficijentZdravlja=" + koeficijentZdravlja +
                ", nutritivneVrijednostiList=" + nutritivneVrijednostiList +
                '}';
    }
}
