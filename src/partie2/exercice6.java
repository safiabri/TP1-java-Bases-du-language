package partie2;

import java.util.Scanner;

public class exercice6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] tab = new int[10];

        System.out.println("Entrez 10 nombres:");
        for (int i = 0; i < 10; i++) {
            tab[i] = sc.nextInt();
        }
        
        System.out.print("Entrez le nombre à chercher: ");
        int x = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < 10; i++) {
            if (tab[i] == x) {
                System.out.println("Position: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Non trouvé");
        }

        sc.close();
    }
}
