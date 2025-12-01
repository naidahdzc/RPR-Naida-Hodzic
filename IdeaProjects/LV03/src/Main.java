//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Voce jabuka=new Voce("M" +
                "alus domestica", "Bosna i Hercegovina", 1.1);
        jabuka.dodajNutritivnuVrijednost("ugljikohidrati", 20);
        jabuka.dodajNutritivnuVrijednost("vlakna", 33);
        System.out.println(jabuka);
        System.out.println("Broj kalorija: "+jabuka.DajBrojKalorija());
        if(jabuka.Zdravlje()) System.out.println("Jabuka je zdrava.");
        else System.out.println("Jabuka nije zdrava.");

        Povrce krastavac= new Povrce("Cucumis savitus", "Srbija", 0.8);
        krastavac.dodajNutritivnuVrijednost("proteini", 2);
        krastavac.dodajNutritivnuVrijednost("masti", 1.2);
        System.out.println(krastavac);
        System.out.println("Broj kalorija: "+krastavac.DajBrojKalorija());
        if(jabuka.Zdravlje()) System.out.println("Krastavac je zdrav.");
        else System.out.println("Krastavac nije zdrav.");

        Meso piletina=new Meso(Vrsta.PILETINA, "Hrvatska",2.3);
        piletina.dodajNutritivnuVrijednost("proteini", 23);
        piletina.dodajNutritivnuVrijednost("masti", 21);
        System.out.println(piletina);
        System.out.println("Broj kalorija: "+piletina.DajBrojKalorija());
        if(piletina.Zdravlje()) System.out.println("Piletina je zdrava.");
        else System.out.println("Piletina nije zdrava.");

        Prodavac p1=new Prodavac("Lejla", "Isic", 1, "LIC1234501");
        Prodavac p2 =new Prodavac("Seid", "Mikic", 4, "LIC098765");
        System.out.println(p1);
        System.out.println(p2);
        if(p1.Zdravlje()) System.out.println("Prodavac ime: "+p1.getIme() +" prezime: "+p1.getPrezime()+" je zdrav");
        else System.out.println("Prodavac ime: "+p1.getIme() +" prezime: "+p1.getPrezime()+" nije zdrav");
        if(p2.Zdravlje()) System.out.println("Prodavac ime: "+p2.getIme() +" prezime: "+p2.getPrezime()+" je zdrav");
        else System.out.println("Prodavac ime: "+p2.getIme() +" prezime: "+p2.getPrezime()+" nije zdrav");


        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    }
}