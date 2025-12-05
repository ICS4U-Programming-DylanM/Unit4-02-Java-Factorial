//imports
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

/**
 * This program reads lines from input.txt,
 * and returns the factorial of each number using recursion.
 *
 * @author Dylan Mutabazi
 * @version 1.0
 * @since 2025-December
 */

final class Factorial {

    /**
     * Prevent instantiation.
     */
    private Factorial() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Computes factorial of a number using recursion.
     *
     * @param n the number
     * @return factorial of n
     */


    public static int recFactorial(final int n) {
        // Base case: if number is <= 1 return 1
        if (n <= 1) {
            return 1;
        }
        // call recFactorial and returns n!
        return n * recFactorial(n - 1);
    }

   /**
     * Entrypoint of the program.
     *
     * @param args command-line arguments (unused)
     */

    public static void main(final String[] args) {
        // creates File objects for input and output files

        File inputFile = new File("input.txt");
        File outputFile = new File("output.txt");

        try {

            // File handling with try-catch for exceptions

            Scanner scanner = new Scanner(inputFile);
            FileWriter out = new FileWriter(outputFile);

            // Read each line, calles function, and write to output.txt
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int number = Integer.parseInt(line.trim());

                int result = recFactorial(number);

                out.write(result + "\n");
            }

            // Close the scanner and writer
            scanner.close();
            out.close();

            // Prints out crashes/errors that may occur.
        } catch (FileNotFoundException e) {
            System.err.println("Input file not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error writing to output file: "
            + e.getMessage());
        }
    }
}
