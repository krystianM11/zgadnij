import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random los = new Random();
        Scanner scanner = new Scanner(System.in);

        int wylosowana = los.nextInt(101); // losuje 0–100
        int liczba;

        System.out.println("Zgadnij liczbę od 0 do 100");

        do {
            System.out.print("Podaj liczbę: ");
            liczba = scanner.nextInt();

            if (liczba < wylosowana) {
                System.out.println("Za mało!");
            }
            else if (liczba > wylosowana) {
                System.out.println("Za dużo!");
            }

        } while (liczba != wylosowana);

        System.out.println("Brawo! Zgadłeś.");

        scanner.close();
    }
}
