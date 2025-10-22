//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int n;
        Scanner ulaz = new Scanner(System.in);

        while (true) {
            System.out.print("Unesite n: ");
            n = ulaz.nextInt();

            if (n < 2) {
                System.out.println("Nije moguće izvršiti izračunavanje prostih brojeva.");
                return;
            } else if (n > 500) {
                System.out.println("Uneseni broj je prevelik!");

            } else {
                break;
            }
        }

        System.out.println("Prosti brojevi između 2 i " + (2 * n) + " su:");
        for (int i = 2; i <= 2 * n; i++) {
            if (DaLiJeProst(i)) {
                System.out.println(i);
            }
        }
    }
    static boolean DaLiJeProst (int n){
        for(int i=2; i<n; i++){
        if(n%i==0) return false;

        }
        return true;
    }
}