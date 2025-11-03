import java.util.Random;
import java.util.Scanner;

public class Lab_09_ArrayStuff {

    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        Random rand = new Random();
        Scanner in = new Scanner(System.in);

        // Fill the array with random values from 1 to 100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        // Display the array values separated by " | "
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + " | ");
        }
        System.out.println(); // move to next line

        // Calculate and display sum and average
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("The sum of the values in dataPoints is: " + sum);
        System.out.println("The average of the values in dataPoints is: " + average);

        // Task 5: Prompt user for a value to search
        int userVal = SafeInput.getRangedInt(in, "Enter a value to search for", 1, 100);

        // Task 6: Count how many times the value appears
        int count = 0;
        for (int val : dataPoints) {
            if (val == userVal) {
                count++;
            }
        }
        System.out.println("The value " + userVal + " was found " + count + " time(s) in the array.");

        // Task 7: Find the first occurrence of another value
        int searchVal = SafeInput.getRangedInt(in, "Enter another value to search for", 1, 100);
        boolean found = false;
        int position = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal) {
                found = true;
                position = i;
                break;
            }
        }
        if (found) {
            System.out.println("The value " + searchVal + " was found at array index " + position + ".");
        } else {
            System.out.println("The value " + searchVal + " was not found in the array.");
        }

        // Task 8: Find min and max values
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in dataPoints is: " + min);
        System.out.println("The maximum value in dataPoints is: " + max);

        // Task 9: Convert to double[] and call getAverage
        double[] dataPointsDouble = new double[dataPoints.length];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPointsDouble[i] = dataPoints[i];
        }
        System.out.println("Average of dataPoints using getAverage method is: " + getAverage(dataPointsDouble));
    }

    // Task 9: Static method to calculate average of double[]
    public static double getAverage(double[] values) {
        double sum = 0;
        for (double val : values) {
            sum += val;
        }
        return sum / values.length;
    }
}