
public class LoopWorkout {
    public static void main(String[] args) {

        // 1. Print 1 to 20
        // The loop runs 20 times.
        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        // 2. Print 20 down to 1
        // The loop runs 20 times.
        for (int i = 20; i >= 1; i--) {
            System.out.print(i + " ");
        }

        System.out.println();

        // 3. Print multiples of 5 from 5 to 100
        // The loop runs 20 times.
        for (int i = 5; i <= 100; i += 5) {
            System.out.print(i + " ");
        }

        System.out.println();

        // 4. Print odd numbers from 1 to 19
        // The loop runs 10 times.
        for (int i = 1; i <= 19; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println();

        // 5. Celsius to Fahrenheit using a for loop
        // The loop runs 11 times.
        System.out.println("Celsius    Fahrenheit");

        for (int c = 0; c <= 100; c += 10) {
            int f = c * 9 / 5 + 32;
            System.out.println(c + "          " + f);
        }

        // 6. Celsius to Fahrenheit using a while loop
        // The loop runs 11 times.
        System.out.println("Celsius    Fahrenheit");

        int c = 0;

        while (c <= 100) {
            int f = c * 9 / 5 + 32;
            System.out.println(c + "          " + f);
            c += 10;
        }

        // Comment:
        // The for loop reads better because the starting value,
        // condition, and increment are all in one place.
    }
}
