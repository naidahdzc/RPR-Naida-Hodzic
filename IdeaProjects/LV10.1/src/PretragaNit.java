public class PretragaNit extends Thread {
    Integer pocetak, kraj;
    Integer trazeniBroj;

    public PretragaNit(Integer pocetak, Integer kraj, Integer trazeniBroj) {
        this.pocetak = pocetak;
        this.kraj = kraj;
        this.trazeniBroj = trazeniBroj;
    }

    public void run() {
        for (int i = pocetak; i < kraj; i++) {
            if (Main.brojevi.get(i).equals(trazeniBroj)) {
                System.out.println("Broj pronađen na indexu: " + i);
                break;
            }
        }
    }
}
