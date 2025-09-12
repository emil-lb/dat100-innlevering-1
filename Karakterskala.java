import java.util.Scanner;

public class KarakterskalaMedKontroll {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        for (int i = 1; i <= 10; i++) {
            int poengsum;
            do {
                System.out.print("Skriv inn poengsum for student " + i + " (mellom 0 og 100): ");
                poengsum = input.nextInt();
                if (poengsum > 100 || poengsum < 0) {
                    System.out.println("Ugyldig poengsum. Vennligst prøv igjen.");
                }
            } while (poengsum > 100 || poengsum < 0);
            
            if (poengsum >= 90) {
                System.out.println("Karakter: A");
            } else if (poengsum >= 80) {
                System.out.println("Karakter: B");
            } else if (poengsum >= 60) {
                System.out.println("Karakter: C");
            } else if (poengsum >= 50) {
                System.out.println("Karakter: D");
            } else if (poengsum >= 40) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
        }
        
        input.close();
    }
}