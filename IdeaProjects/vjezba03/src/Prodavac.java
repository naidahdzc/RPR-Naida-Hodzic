public class Prodavac {
    private String ime;
    private String prezime;
    private Integer brojStanda;
    private String IDLicenca;

    public Prodavac(String ime, String prezime, Integer brojStanda, String IDLicenca) {
        this.ime = ime;
        this.prezime = prezime;
        this.brojStanda = brojStanda;
        this.IDLicenca = IDLicenca;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Integer getBrojStanda() {
        return brojStanda;
    }

    public void setBrojStanda(Integer brojStanda) {
        this.brojStanda = brojStanda;
    }

    public String getIDLicenca() {
        return IDLicenca;
    }

    public void setIDLicenca(String IDLicenca) {
        this.IDLicenca = IDLicenca;
    }

    @Override
    public String toString() {
        return "Prodavac{" +
                "ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", brojStanda=" + brojStanda +
                ", IDLicende='" + IDLicenca + '\'' +
                '}';
    }


    public  boolean Zdravlje (){
        return IDLicenca!=null && IDLicenca.endsWith("01");
    }
}

