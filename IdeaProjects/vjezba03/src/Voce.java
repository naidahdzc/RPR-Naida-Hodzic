import java.util.ArrayList;
import java.util.List;

public class Voce extends Biljka implements Informacije{

    public Voce( String latinskiNaziv, String zemljaPorijekla, Double koefZdravlja) {
        super(latinskiNaziv,zemljaPorijekla, koefZdravlja);
    }

    @Override
    public boolean Zdravlje(){
        double kalorije=DajBrojKalorija();
        return kalorije<50 && koeficijentZdravlja>0.75;
    }

    @Override
    public String toString() {
        return "Voce{" +
                "latinskiNaziv='" + latinskiNaziv + '\'' +
                ", zemljaPorijekla='" + zemljaPorijekla + '\'' +
                ", koeficijentZdravlja=" + koeficijentZdravlja +
                ", nutritivneVrijednostiList=" + nutritivneVrijednostiList +
                '}';
    }
}
