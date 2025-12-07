package view;

import model.Osoba;

public class OsobaView {
    private String ulazniTekst;
    private String poruka;

    public String getUlazniTekst(){
        return ulazniTekst;
    }
    public String getPoruka(){
        return poruka;
    }
    public void setUlazniTekst(String ulazniTekst){
        this.ulazniTekst=ulazniTekst;
    }
    public void setPoruka(String poruka){
        this.poruka=poruka;
    }

}

