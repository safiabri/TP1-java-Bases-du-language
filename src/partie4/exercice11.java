package partie4;

import java.util.Scanner;

public class exercice11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Entrez une chaine: ");
        String s = sc.nextLine();
        int longueur = s.length();

 
        System.out.println("Longueur = " + longueur);

        sc.close();
    }
}