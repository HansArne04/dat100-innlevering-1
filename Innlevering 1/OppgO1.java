import java.util.Scanner;

public class OppgO1 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Inntekt: ");
        int inntekt = in.nextInt();

        if (inntekt < 217400){
            System.out.println("Ingen trinnskatt");
        } else if (217401<inntekt && inntekt<306050) {
            double skatt = inntekt * 0.017;
            System.out.println(skatt +"kr trinnskatt");

        } else if (inntekt > 306051 && inntekt < 697150) {
            double skatt = inntekt * 0.04;
            System.out.println(skatt +"kr trinnskatt");
        } else if (inntekt > 697151 && inntekt < 942400) {
            double skatt = inntekt * 0.137;
            System.out.println(skatt + "kr trinnskatt");
        } else if (inntekt > 942401 && inntekt < 1410750) {
            double skatt = inntekt * 0.167;
            System.out.println(skatt + "kr trinnskatt");
        } else if (inntekt > 1410751 ) {
            double skatt = inntekt * 0.177;
            System.out.println(skatt + "kr trinnskatt");
        }
    }
}