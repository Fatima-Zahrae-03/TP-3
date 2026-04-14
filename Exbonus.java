package tp3;
import java.util.Scanner;
import java.util.Random;
public class Exbonus {
public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        int nombreSecret = random.nextInt(10) + 1; 
        int tentative = 0;
        int essai;
        
        System.out.println("Devinez un nombre nombre (1-10) ");
        
        do {
            System.out.print("Votre essai : ");
            essai = sc.nextInt();
            tentative++;
            
            if (essai < nombreSecret) {
                System.out.println("Tres petit");
            } else if (essai > nombreSecret) {
                System.out.println("Tres grand ");
            } else {
                System.out.println("Tu as Trouvé le nombre ");
            }
        } while (essai != nombreSecret);
        int score = 100 - (tentative - 1) * 10;
        if (score < 0) {
            score = 0;
        }

        System.out.println(" Nombre de tentatives : " + tentative);
        System.out.println("Votre score : " + score);

        sc.close();
    }
}


	


