package partie4;

import java.util.Scanner;

public class exercice13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez une chaine: ");
        String s = sc.nextLine();

        String inv = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            inv += s.charAt(i);
        }

        System.out.println("Inverse = " + inv);

        sc.close();
    }
}