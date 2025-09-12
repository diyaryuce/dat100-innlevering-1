import java.util.Scanner;

public class Oppgave3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Skriv inn et positiv heltall: ");
        int n = in.nextInt();

        if (n <= 0) {
            System.out.println("Ugyldig tall. Tallet må være positiv (større enn 0).");
        } else {
            long fakultet = 1;
            for (int i = 1; i <= n; i++) {
                fakultet *= i;
            }
            System.out.println(n + "! = " + fakultet);
        }
    }
}
