package model;

import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.*;


public class Osoba {
    private Integer id;
    private String ime, prezime, adresa;
    private LocalDate datumRodjenja;
    private String maticniBroj;
    private Uloga uloga;

    public Integer getId(){return id;}
    public String getIme(){return ime;}
    public String getPrezime(){return prezime;}
    public String getAdresa(){return adresa;}
    public LocalDate getDatumRodjenja(){return datumRodjenja;}
    public String getMaticniBroj(){return maticniBroj;}
    public Uloga   getUloga(){return uloga;}

    public void setIme(String ime) {
        if(ime==null || ime.length()<2 || ime.length()>50){
            throw new IllegalArgumentException("Ime mora imati izmedju 2 i 5- znakova.");
        }
        this.ime=ime;

    }
    public void setId(Integer id){
        this.id=id;
    }
    public void setPrezime(String prezime){
        this.prezime=prezime;
    }
    public void setAdresa(String adresa){
        this.adresa=adresa;
    }
    public void setDatumRodjenja(LocalDate datumRodjenja){
        this.datumRodjenja=datumRodjenja;
    }
    public void setUloga(Uloga uloga){
        this.uloga=uloga;
    }
    public void setMaticniBroj(String maticniBroj) {
        if(maticniBroj==null || maticniBroj.trim().isEmpty() || maticniBroj.length()!=13)
        {
            throw new IllegalArgumentException("Maticn broj mora imati tacno 13 karaktera!");
        }
        else if(!ProvjeriMaticniBroj(maticniBroj)){
            throw new IllegalArgumentException("Maticni broj se ne poklapa sa datumom rodjenja!");
        }
        this.maticniBroj=maticniBroj;
    }

    public boolean ProvjeriMaticniBroj(String maticniBroj)
    {
        boolean danIsti = datumRodjenja.getDayOfMonth() ==
                Integer.parseInt(maticniBroj.substring(0, 2)), mjesecIsti =
                datumRodjenja.getMonthValue() ==
                        Integer.parseInt(maticniBroj.substring(2, 4)), godinaIsta =
                datumRodjenja.getYear() % 1000 ==
                        Integer.parseInt(maticniBroj.substring(4, 7));
        return (danIsti && mjesecIsti && godinaIsta);
    }
    public String DajInformacije()
    {
        return "Ime i prezime: " + ime + " " + prezime;
    }

    public Osoba(Integer id, String ime , String prezime, String adresa, LocalDate datumRodjenja,
                 String maticniBroj, Uloga uloga){
        setAdresa(adresa);
        setId(id);
        setIme(ime);
        setPrezime(prezime);
        setDatumRodjenja(datumRodjenja);
        setMaticniBroj(maticniBroj);
        setUloga(uloga);
    }


    public boolean mozeUcestvovatiUProjektu(boolean voditeljProjekta){
        if(this.uloga==Uloga.NASTAVNO_OSOBLJE || (!voditeljProjekta && this.uloga==Uloga.STUDENT)){
            return true;
        }
        return false;
    }
    public boolean imaPravoNaStipendiju(){
        return  this.uloga==Uloga.STUDENT;
    }

    public static List<Osoba> ucitajOsobeIzTxtDatoteke(String putanjaDoDatoteke) throws IOException, ParseException {
        List<Osoba> osobe = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(putanjaDoDatoteke));
        String linija;
        while ((linija = reader.readLine()) != null) {
            String[] polja = linija.split(", ");
            if (polja.length == 7) {
                Integer id = Integer.parseInt(polja[0]);
                String ime = polja[1];
                String prezime = polja[2];
                String adresa = polja[3];
                LocalDate datumRodjenja = LocalDate.parse(polja[4]);
                String maticniBroj = polja[5];
                Uloga uloga = Uloga.valueOf(polja[6].toUpperCase());
                Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj,uloga);
                osobe.add(osoba);
            }
        }
        reader.close();
        return osobe;
    }

    public static List<Osoba> ucitajOsobeIzXmlDatoteke(String putanjaDoDatoteke) throws Exception {
        List<Osoba> osobe = new ArrayList<>();
        File xmlDatoteka = new File(putanjaDoDatoteke);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(xmlDatoteka);
        doc.getDocumentElement().normalize();
        return osobe;
    }

}
