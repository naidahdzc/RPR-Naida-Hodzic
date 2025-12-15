import java.util.List;

public class Meso extends Biljka implements Informacije {
    Vrsta vrstaMesa;

    public Meso( Vrsta vrstaMesa, String zemljaPorijekla, Double koefZdravlja) {
        super(vrstaMesa.name(), zemljaPorijekla, koefZdravlja);
        this.vrstaMesa = vrstaMesa;
    }

    @Override
    public double DajBrojKalorija(){
        return super.DajBrojKalorija()*1.2;
    }
    @Override
    public boolean Zdravlje() {
        return koeficijentZdravlja > 0.95;
    }

    @Override
    public String toString() {
        return "Meso{" +
                "vrstaMesa=" + vrstaMesa +
                ", latinskiNaziv='" + latinskiNaziv + '\'' +
                ", zemljaPorijekla='" + zemljaPorijekla + '\'' +
                ", koeficijentZdravlja=" + koeficijentZdravlja +
                ", nutritivneVrijednostiList=" + nutritivneVrijednostiList +
                '}';
    }
}
