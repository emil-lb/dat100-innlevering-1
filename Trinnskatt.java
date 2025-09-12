import java.util.Scanner;

public class Trinnskatt {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt i kr: ");
        double inntekt = input.nextDouble();

        double trinnskatt = 0;
        
        // Trinn 5: Inntekt over 1 410 750 kr
        if (inntekt > 1410750) {
            trinnskatt += (inntekt - 1410750) * 0.177; // 17,7%
            inntekt = 1410750;
        }

        // Trinn 4: Inntekt mellom 942 401 og 1 410 750 kr
        if (inntekt > 942400) {
            trinnskatt += (inntekt - 942400) * 0.167; // 16,7%
            inntekt = 942400;
        }

        // Trinn 3: Inntekt mellom 697 151 og 942 400 kr
        if (inntekt > 697150) {
            trinnskatt += (inntekt - 697150) * 0.137; // 13,7%
            inntekt = 697150;
        }
        
        // Trinn 2: Inntekt mellom 306 051 og 697 150 kr
        if (inntekt > 306050) {
            trinnskatt += (inntekt - 306050) * 0.040; // 4,0%
            inntekt = 306050;
        }
        
        // Trinn 1: Inntekt mellom 217 401 og 306 050 kr
        if (inntekt > 217400) {
            trinnskatt += (inntekt - 217400) * 0.017; // 1,7%
        }

        System.out.println("Beregnet trinnskatt er: " + trinnskatt + " kr");

        input.close();
    }
}