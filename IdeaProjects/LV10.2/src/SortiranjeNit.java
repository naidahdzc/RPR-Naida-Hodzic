import java.util.concurrent.atomic.AtomicBoolean;

public class SortiranjeNit extends Thread {
    private AtomicBoolean zamjena;

    public SortiranjeNit(AtomicBoolean zamjena) {
        this.zamjena = zamjena;
    }

    @Override
    public void run() {

        while (zamjena.get()) {
            zamjena.set(false);

            for (int i = 0; i < Main.brojevi.size() - 1; i++) {
                synchronized (Main.brojevi) {
                    if (Main.brojevi.get(i) > Main.brojevi.get(i + 1)) {
                        int temp = Main.brojevi.get(i);
                        Main.brojevi.set(i, Main.brojevi.get(i + 1));
                        Main.brojevi.set(i + 1, temp);
                        zamjena.set(true);
                    }
                }
            }
        }
    }
}
