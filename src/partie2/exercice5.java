package partie2;
import java.util.Scanner;

public class exercice5 {


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int N = sc.nextInt();
	        int[] tab = new int[N];

	        for (int i = 0; i < N; i++) {
	            tab[i] = sc.nextInt();
	        }

	        for (int i = 0; i < N; i++) {
	            System.out.println(tab[i]);
	        }
	        sc.close();
	    }
	    
	}
	
