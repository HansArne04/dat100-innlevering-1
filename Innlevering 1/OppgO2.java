import java.util.Scanner;
public class OppgO2 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        for (int i = 0; i < 11; i++) {



            System.out.print("Poengsum: ");
            int poeng = in.nextInt();

            while (poeng < 0 || poeng > 100) {
                poeng = 0;
                System.out.print("Poengsum ugyldig, skriv inn gyldig verdi: ");
                poeng = in.nextInt();
            }

            char karakter;
            if (poeng >= 0 && poeng <= 39) {
                karakter = 'F';

            } else if (poeng >= 40 && poeng <= 49) {
                karakter = 'E';

            } else if (poeng >= 50 && poeng <= 59) {
                karakter = 'D';

            } else if (poeng >= 60 && poeng <= 79) {
                karakter = 'C';

            } else if (poeng >= 80 && poeng <= 89) {
                karakter = 'B';

            } else {
                karakter = 'A';

            }
            System.out.println("Karakter: " + karakter);

        }

    }
}
