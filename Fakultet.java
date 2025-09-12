import java.util.Scanner;

public class Fakultet {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Skriv inn et heltall n > 0: ");
        int n = input.nextInt();
        
        if (n < 0) {
            System.out.println("Feilmelding: n må være et positivt heltall.");
        } else {
            long fakultet = 1; // Bruker "long" for å unngå overflow ved store tall
            
            for (int i = 1; i <= n; i++) {
                fakultet = fakultet * i;
            }
            
            System.out.println(n + "! = " + fakultet);
        }
        
        input.close();
    }
}