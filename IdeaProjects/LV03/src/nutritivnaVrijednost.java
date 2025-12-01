 public class nutritivnaVrijednost {
    private String naziv;
    private Double kolicina;
    private String jedinica;

     public nutritivnaVrijednost(String naziv, Double kolicina) {
         this.naziv = naziv;
         this.kolicina = kolicina;

     }

     public String getNaziv() {
         return naziv;
     }

     public void setNaziv(String naziv) {
         this.naziv = naziv;
     }

     public Double getKolicina() {
         return kolicina;
     }

     public void setKolicina(Double kolicina) {
         this.kolicina = kolicina;
     }



     @Override
     public String toString() {
         return "nutritivnaVrijednost{" +
                 "naziv='" + naziv + '\'' +
                 ", kolicina=" + kolicina +
                 '}';
     }
 }
