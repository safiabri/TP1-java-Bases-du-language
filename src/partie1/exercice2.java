package partie1;
import java.util.Scanner;

public class exercice2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez a: ");
        int a = sc.nextInt();

        System.out.print("Entrez b: ");
        int b = sc.nextInt();

        System.out.print("Entrez c: ");
        int c = sc.nextInt();

        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        System.out.println("Max = " + max);

        sc.close();
    }
}

