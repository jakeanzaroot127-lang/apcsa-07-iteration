public class AccumulatorLab {
    public static void main(String[] args) {
        int sum = 0;
        int product = 1;
        int count = 0;
        int i = 0;
        String str = "";

        // 1. In src/AccumulatorLab.java add 1 to 100 with a for loop and a sum. Expect 5050
        for (i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers 1-100: " + sum);

        // 2. Compute 10 factorial with a product accumulator that starts at 1. Expect 3628800
        for (i = 1; i <= 10; i++) {
            product *= i;
        }
        System.out.println("Factorial for numbers 1-10: " + product);

        // 3. Use a while loop to find the first n where n factorial passes 1,000,000. Expect 10
        i = 1;
        product = 1;
        while (product <= 1000000) {
            product *= i;
            i++;
        }
        System.out.println("First Factorial to pass 1 mil: " + (i - 1));

        // 4. Count how many numbers from 1 to 500 are divisible by both 3 and 7. Expect 23
        for (i = 1; i <= 500; i++) {
            if (i % 3 == 0 && i % 7 == 0) {
                count++;
            }
        }
        System.out.println("Numbers 1-500 divisible by 3 and 7: " + count);

        // 5. Build the String 123456789 with a String accumulator, then commit and push.
        for (i = 1; i <= 9; i++) {
            str += i;
        }
        System.out.println(str);
    }
}
