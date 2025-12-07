import java.time.LocalDate;
import java.util.*;
import model.Osoba;
import model.Uloga;
import view.OsobaView;
import controller.OsobaController;

public class Main{
    public  static void main(String[] args){

        Osoba osoba= new Osoba(1,"Lamija","Ramic","Tuzlanska",
                LocalDate.of(2004,9,14),"1409004123456", Uloga.STUDENT);

        System.out.println("Osoba ima pravo na stipendiju: " +
                osoba.imaPravoNaStipendiju());

        OsobaView osobaView= new OsobaView();
        osobaView.setUlazniTekst("Novo ime");

        OsobaController osobaController = new OsobaController(osoba,osobaView);
        osobaController.azurirajIme();

        System.out.println("1 View ispisuje: " + osobaView.getPoruka());

    }
}