package partie2;

import java.util.Scanner;

public class exercice7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez N: ");
        int N = sc.nextInt();

        int[] tab = new int[N];

        System.out.println("Entrez les éléments:");
        for (int i = 0; i < N; i++) {
            tab[i] = sc.nextInt();
        }

        int max = tab[0];

        for (int i = 1; i < N; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
        }

        System.out.println("Max = " + max);

        sc.close();
    }
}