import java.util.Scanner;

public class TimesTable {
    public static void main(String[] args) {

        // 1. Count up from 1 to 10
        int n = 7;

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        // 2. Print a line of dashes
        System.out.println("--------------------");

        // 3. Count down from 10 to 1
        for (int i = 10; i >= 1; i--) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        // 4. Count by 2s from 2 to 10
        System.out.println("--------------------");

        for (int i = 2; i <= 10; i += 2) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        // 5. Ask the user for a number and limit
        System.out.println("--------------------");

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the table number: ");
        n = input.nextInt();

        System.out.print("Enter the limit: ");
        int limit = input.nextInt();

        for (int i = 1; i <= limit; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        input.close();
    }
}
