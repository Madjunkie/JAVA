package ex_16_Arrays;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Lab166_BufferReaderInput {

    public static void main(String[] args) throws IOException {

        //======================================================================
        // BufferedReader
        // Concept:
        // BufferedReader is used to read text input efficiently from the console,
        // files, or other input streams.
        //
        // It reads an entire line of text at once using readLine().
        //
        // Unlike Scanner, BufferedReader is faster because it does not parse
        // primitive data types automatically.
        //
        // Package:
        // java.io
        //======================================================================

        System.out.println("========== BufferedReader Example ==========");

        // Creating a BufferedReader object
        BufferedReader bufferedReader =
                new BufferedReader(new InputStreamReader(System.in));


        //======================================================================
        // InputStreamReader
        // Concept:
        // System.in provides byte input.
        //
        // InputStreamReader converts byte streams into character streams.
        //
        // BufferedReader works only with character streams, so
        // InputStreamReader acts as a bridge between System.in and BufferedReader.
        //======================================================================

        System.out.println("\n========== Taking User Input ==========");

        // Asking user to enter a value
        System.out.println("Enter the value of N :");


        //======================================================================
        // readLine()
        // Concept:
        // Reads an entire line entered by the user.
        //
        // Return Type:
        // String
        //======================================================================

        String input = bufferedReader.readLine();


        //======================================================================
        // trim()
        // Concept:
        // Removes leading and trailing white spaces.
        //
        // Example:
        // "   25   " becomes "25"
        //======================================================================

        String trimmedInput = input.trim();


        //======================================================================
        // Integer.parseInt()
        // Concept:
        // Converts a String into an integer.
        //
        // Input  : "25"
        // Output : 25
        //
        // Throws:
        // NumberFormatException
        // if the String is not a valid integer.
        //======================================================================

        int number = Integer.parseInt(trimmedInput);


        //======================================================================
        // Printing the User Input
        //======================================================================

        System.out.println("\n========== Output ==========");

        System.out.println("Entered Number : " + number);


        //======================================================================
        // Scanner Example (Alternative)
        // Concept:
        // Scanner can directly read primitive data types.
        //
        // Uncomment below code if using Scanner.
        //======================================================================

        /*
        Scanner scanner = new Scanner(System.in);

        int number2 = scanner.nextInt();

        System.out.println(number2);

        scanner.close();
        */


        //======================================================================
        // Why throws IOException?
        //======================================================================
        //
        // readLine() may throw IOException while reading input.
        //
        // Instead of surrounding with try-catch,
        // we declare:
        //
        // throws IOException
        //
        // in the main method.
    }


    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. BufferedReader
     * ---------------------------------------------------------------
     * BufferedReader reads text efficiently by buffering characters.
     *
     * Advantages:
     * ✔ Faster than Scanner
     * ✔ Reads complete lines
     * ✔ Suitable for large input
     *
     * Package:
     * java.io
     *
     * ---------------------------------------------------------------
     * 2. InputStreamReader
     * ---------------------------------------------------------------
     * Converts byte streams into character streams.
     *
     * Flow:
     *
     * System.in
     *     ↓
     * InputStreamReader
     *     ↓
     * BufferedReader
     *
     * ---------------------------------------------------------------
     * 3. readLine()
     * ---------------------------------------------------------------
     * Reads an entire line from the console.
     *
     * Return Type:
     * String
     *
     * Example:
     *
     * Input:
     * 123
     *
     * Output:
     * "123"
     *
     * ---------------------------------------------------------------
     * 4. trim()
     * ---------------------------------------------------------------
     * Removes leading and trailing spaces.
     *
     * Example:
     *
     * "   Madhu   "
     *
     * becomes
     *
     * "Madhu"
     *
     * Useful while reading:
     *
     * ✔ Config Files
     * ✔ Excel Data
     * ✔ API Responses
     * ✔ User Input
     *
     * ---------------------------------------------------------------
     * 5. Integer.parseInt()
     * ---------------------------------------------------------------
     * Converts a numeric String into an int.
     *
     * Example:
     *
     * "25" → 25
     *
     * Throws:
     * NumberFormatException
     * when the input is not a valid integer.
     *
     * ---------------------------------------------------------------
     * 6. IOException
     * ---------------------------------------------------------------
     * Checked Exception.
     *
     * Must be:
     * ✔ handled using try-catch
     * OR
     * ✔ declared using throws.
     *
     * ---------------------------------------------------------------
     * 7. BufferedReader vs Scanner
     * ---------------------------------------------------------------
     *
     * BufferedReader
     * ----------------
     * ✔ Faster
     * ✔ Reads only text
     * ✔ Requires parsing for numbers
     *
     * Scanner
     * --------
     * ✔ Easier to use
     * ✔ Reads int, float, double directly
     * ✔ Slower due to token parsing
     *
     * ---------------------------------------------------------------
     * 8. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * BufferedReader is commonly used for:
     *
     * ✔ Competitive Programming
     * ✔ Reading Large Input Files
     * ✔ Parsing Log Files
     * ✔ Utility Programs
     * ✔ Command-Line Automation Tools
     *
     * Scanner is commonly used for:
     *
     * ✔ Learning Java
     * ✔ Small Console Applications
     * ✔ Demo Programs
     *
     * ---------------------------------------------------------------
     * 9. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Why is BufferedReader faster than Scanner?
     *
     * Scanner performs token parsing and regex processing,
     * whereas BufferedReader simply reads characters into a buffer.
     *
     * ---------------------------------------------------------------
     *
     * Q2. Why do we use InputStreamReader?
     *
     * Because System.in provides bytes, while BufferedReader
     * works with character streams.
     *
     * ---------------------------------------------------------------
     *
     * Q3. Why use Integer.parseInt()?
     *
     * readLine() always returns a String.
     * Integer.parseInt() converts that String into an int.
     *
     * ---------------------------------------------------------------
     * 10. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Close BufferedReader when finished (or use try-with-resources).
     *
     * ✔ Use trim() before parsing user input.
     *
     * ✔ Handle NumberFormatException for invalid numeric input.
     *
     * ✔ Prefer Scanner for beginners and small programs.
     *
     * ✔ Prefer BufferedReader for high-performance input processing.
     *
     * ===============================================================
     */
}