import java.util.Scanner;
public class OppgO3 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Skriv et tall: ");
        int n = in.nextInt();
        int i = 0;
        int sum = 1;
        do {
            sum *= (n-i);
            i++;
        } while (n != i);
        System.out.println(sum);
