import java.util.Scanner;

public class StatsCollector {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Declare variables before the loop
        int count = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int highScores = 0;

        // Ask for the first score
        System.out.print("Enter a score (-1 to stop): ");
        int score = in.nextInt();

        // Keep reading scores until -1
        while (score != -1) {

            count++;
            sum += score;

            // Update minimum
            if (score < min) {
                min = score;
            }

            // Update maximum
            if (score > max) {
                max = score;
            }

            // Count scores of 90 or higher
            if (score >= 90) {
                highScores++;
            }

            // Read the next score
            System.out.print("Enter a score (-1 to stop): ");
            score = in.nextInt();
        }

        // Print results
        if (count == 0) {
            System.out.println("No scores were entered.");
        } else {
            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
            System.out.println("Minimum: " + min);
            System.out.println("Maximum: " + max);
            System.out.println("Average: " + (double) sum / count);

            double percent = (double) highScores / count * 100;

            System.out.println("Scores 90 or higher: " + highScores);
            System.out.println("Percent 90 or higher: " + percent + "%");
        }

        in.close();
    }
}
