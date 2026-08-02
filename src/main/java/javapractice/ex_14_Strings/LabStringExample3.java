package javapractice.ex_14_Strings;

public class LabStringExample3 {

    public static void main(String[] args) {

        //======================================================================
        // substring(int beginIndex)
        // Concept:
        // Returns a new String starting from the specified index
        // till the end of the original String.
        // Original String remains unchanged because Strings are immutable.
        //======================================================================

        System.out.println("========== substring() ==========");

        String s = "Java".substring(2);
        System.out.println(s);     // Output : va

        /*
         * Examples:
         *
         * "unhappy".substring(2)  -> "happy"
         * "Harbison".substring(3) -> "bison"
         * "emptiness".substring(9)-> "" (empty string)
         */


        //======================================================================
        // toCharArray()
        // Concept:
        // Converts a String into a character array.
        // Useful when we want to process every character individually.
        //======================================================================

        System.out.println("\n========== toCharArray() ==========");

        char[] arr = "Java".toCharArray();

        System.out.println(arr);    // Java

        // Printing each character separately
        for (char ch : arr) {
            System.out.println(ch);
        }


        //======================================================================
        // isBlank()
        // Concept:
        // Returns true if the String contains only whitespace characters
        // (space, tab, newline) or is empty.
        //
        // Introduced in Java 11.
        //======================================================================

        System.out.println("\n========== isBlank() ==========");

        boolean isBlank = "   ".isBlank();

        System.out.println(isBlank);      // true


        //======================================================================
        // isEmpty()
        // Concept:
        // Returns true only if the length of the String is zero.
        // A String containing spaces is NOT empty.
        //======================================================================

        System.out.println("\n========== isEmpty() ==========");

        boolean isEmpty = "".isEmpty();

        System.out.println(isEmpty);      // true


        //======================================================================
        // repeat(int count)
        // Concept:
        // Creates a new String by repeating the original String
        // specified number of times.
        // Introduced in Java 11.
        //======================================================================

        System.out.println("\n========== repeat() ==========");

        String repeat1 = "ab".repeat(3);
        String repeat2 = "Pramod".repeat(3);

        System.out.println(repeat1);      // ababab
        System.out.println(repeat2);      // PramodPramodPramod


        //======================================================================
        // equalsIgnoreCase()
        // Concept:
        // Compares two Strings without considering uppercase
        // and lowercase differences.
        // Returns true if both Strings contain the same text.
        //======================================================================

        System.out.println("\n========== equalsIgnoreCase() ==========");

        boolean equal = "Java".equalsIgnoreCase("java");

        System.out.println(equal);        // true


        //======================================================================
        // lines()
        // Concept:
        // Splits the String into lines using line separators
        // such as \n and returns a Stream of lines.
        // Here we count how many lines exist.
        //
        // Introduced in Java 11.
        //======================================================================

        System.out.println("\n========== lines() ==========");

        long count = "a\nb\nc".lines().count();

        System.out.println(count);        // 3


        //======================================================================
        // repeat() used for formatting
        // Concept:
        // repeat() is commonly used to print separators
        // for better readability in console output.
        //======================================================================

        System.out.println("\n========== Formatting Example ==========");

        System.out.println("=".repeat(10));
        System.out.println("Here we got!!");
        System.out.println("=".repeat(10));


        //======================================================================
        // charAt(int index)
        // Concept:
        // Returns the character present at the specified index.
        // Index starts from 0.
        //======================================================================

        System.out.println("\n========== charAt() ==========");

        String str = "Java";
        char c = str.charAt(2);

        System.out.println(c);   // v


        //======================================================================
        // compareTo(String anotherString)
        // Concept:
        // Compares two Strings lexicographically (Dictionary Order).
        //
        // Returns:
        // 0  -> Strings are equal.
        // <0 -> First String is smaller.
        // >0 -> First String is greater.
        //
        // Comparison is case-sensitive.
        //======================================================================

        System.out.println("\n========== compareTo() ==========");

        int result = "ABC".compareTo("abc");
        int result1 = "abc".compareTo("abc");
        int result2 = "abc".compareTo("ABC");

        System.out.println(result);   // Negative
        System.out.println(result1);  // 0
        System.out.println(result2);  // Positive


        //======================================================================
        // indexOf()
        // Concept:
        // Returns the index of the first occurrence of a character
        // or substring.
        // Returns -1 if not found.
        //======================================================================

        System.out.println("\n========== indexOf() ==========");

        int firstIndex = "Java".indexOf("a");

        System.out.println(firstIndex);   // 1


        //======================================================================
        // lastIndexOf()
        // Concept:
        // Returns the index of the last occurrence of the character
        // or substring.
        //======================================================================

        System.out.println("\n========== lastIndexOf() ==========");

        int lastIndex = "Java".lastIndexOf("a");

        System.out.println(lastIndex);   // 3


        //======================================================================
        // isEmpty() - Example 2
        // Concept:
        // Demonstrates that an empty String has a length of zero.
        //======================================================================

        System.out.println("\n========== isEmpty() Example 2 ==========");

        boolean isEmptyExample = "".isEmpty();

        System.out.println(isEmptyExample);      // true


        //======================================================================
        // join()
        // Concept:
        // Joins multiple Strings using a delimiter.
        //======================================================================

        System.out.println("\n========== join() ==========");

        String joined = String.join("*", "Java", "Python");

        System.out.println(joined);     // Java*Python


        //======================================================================
        // replace()
        // Concept:
        // Replaces all occurrences of a character or substring
        // with another character or substring.
        // Original String is not modified.
        //======================================================================

        System.out.println("\n========== replace() ==========");

        String replaced = "Java".replace('a', 'o');

        System.out.println(replaced);   // Jovo


        //======================================================================
        // startsWith()
        // Concept:
        // Checks whether a String starts with the specified prefix.
        // Returns true or false.
        //======================================================================

        System.out.println("\n========== startsWith() ==========");

        boolean starts = "Java".startsWith("Ja");

        System.out.println(starts);     // true


        //======================================================================
        // concat()
        // Concept:
        // Appends one String to another.
        // Returns a new String.
        // Original String remains unchanged because Strings are immutable.
        //======================================================================

        System.out.println("\n========== concat() ==========");

        String concatenated = "Java".concat("Mava");

        System.out.println(concatenated);   // JavaMava
    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. String Class Overview
     * ---------------------------------------------------------------
     * String is one of the most frequently used classes in Java.
     *
     * Package:
     * java.lang.String
     *
     * Features:
     * ✔ Immutable
     * ✔ Final Class
     * ✔ Thread Safe
     * ✔ Serializable
     *
     * Most Selenium, API, and Automation Frameworks heavily rely on
     * String manipulation.
     *
     * ---------------------------------------------------------------
     * 2. String Immutability
     * ---------------------------------------------------------------
     * Every String operation creates a NEW String object.
     *
     * Example:
     *
     * String s = "Java";
     * s.concat(" Selenium");
     *
     * Original:
     * Java
     *
     * New Object:
     * Java Selenium
     *
     * The original String never changes.
     *
     * ---------------------------------------------------------------
     * 3. substring()
     * ---------------------------------------------------------------
     * Extracts a portion of the String.
     *
     * Time Complexity:
     * O(n)
     *
     * Automation Usage:
     * ✔ Extract Order ID
     * ✔ Extract Date
     * ✔ Extract Transaction Number
     * ✔ Extract Dynamic Tokens
     *
     * ---------------------------------------------------------------
     * 4. toCharArray()
     * ---------------------------------------------------------------
     * Converts a String into a Character Array.
     *
     * Time Complexity:
     * O(n)
     *
     * Automation Usage:
     * ✔ Password Validation
     * ✔ CAPTCHA Parsing
     * ✔ Character Comparison
     *
     * ---------------------------------------------------------------
     * 5. isBlank() vs isEmpty()
     * ---------------------------------------------------------------
     *
     * isEmpty()
     * ----------
     * Checks whether String length is zero.
     *
     * "" -> true
     *
     * " " -> false
     *
     * ---------------------------------------------------------------
     *
     * isBlank()
     * ----------
     * Checks whether String contains only whitespace.
     *
     * "" -> true
     * "   " -> true
     *
     * Introduced in Java 11.
     *
     * Automation Usage:
     * ✔ Form Validation
     * ✔ API Response Validation
     * ✔ Excel Cell Validation
     *
     * ---------------------------------------------------------------
     * 6. repeat()
     * ---------------------------------------------------------------
     * Creates multiple copies of the String.
     *
     * Introduced in Java 11.
     *
     * Automation Usage:
     * ✔ Console Formatting
     * ✔ Report Generation
     * ✔ Log Formatting
     *
     * ---------------------------------------------------------------
     * 7. equalsIgnoreCase()
     * ---------------------------------------------------------------
     * Compares Strings without considering case.
     *
     * Automation Usage:
     * ✔ Browser Validation
     * ✔ Environment Validation
     * ✔ Status Comparison
     * ✔ Role Validation
     *
     * ---------------------------------------------------------------
     * 8. lines()
     * ---------------------------------------------------------------
     * Converts a multiline String into Stream<String>.
     *
     * Introduced in Java 11.
     *
     * Automation Usage:
     * ✔ Log File Processing
     * ✔ API Response Parsing
     * ✔ Text File Validation
     *
     * ---------------------------------------------------------------
     * 9. charAt()
     * ---------------------------------------------------------------
     * Returns the character at a specific index.
     *
     * Time Complexity:
     * O(1)
     *
     * Automation Usage:
     * ✔ OTP Verification
     * ✔ Character Validation
     * ✔ Password Rule Validation
     *
     * ---------------------------------------------------------------
     * 10. compareTo()
     * ---------------------------------------------------------------
     * Performs lexicographical comparison.
     *
     * Returns:
     *
     * 0  -> Equal
     * <0 -> Smaller
     * >0 -> Greater
     *
     * Comparison is Case Sensitive.
     *
     * ---------------------------------------------------------------
     * 11. indexOf() and lastIndexOf()
     * ---------------------------------------------------------------
     * indexOf()
     * Returns first occurrence.
     *
     * lastIndexOf()
     * Returns last occurrence.
     *
     * Automation Usage:
     * ✔ Parse URLs
     * ✔ Parse File Paths
     * ✔ Extract Dynamic Data
     *
     * ---------------------------------------------------------------
     * 12. join()
     * ---------------------------------------------------------------
     * Joins multiple Strings using a delimiter.
     *
     * Automation Usage:
     * ✔ CSV Generation
     * ✔ SQL Query Building
     * ✔ JSON Payload Creation
     *
     * ---------------------------------------------------------------
     * 13. replace()
     * ---------------------------------------------------------------
     * Replaces characters or substrings.
     *
     * Automation Usage:
     * ✔ Remove Special Characters
     * ✔ Clean Test Data
     * ✔ Format API Responses
     *
     * ---------------------------------------------------------------
     * 14. startsWith()
     * ---------------------------------------------------------------
     * Checks whether a String starts with a given prefix.
     *
     * Automation Usage:
     * ✔ URL Validation
     * ✔ File Name Validation
     * ✔ API Endpoint Verification
     *
     * ---------------------------------------------------------------
     * 15. concat()
     * ---------------------------------------------------------------
     * Appends one String to another.
     *
     * Returns a NEW String object.
     *
     * Automation Usage:
     * ✔ Dynamic XPath
     * ✔ Dynamic CSS Selectors
     * ✔ Report Messages
     * ✔ URL Construction
     *
     * ---------------------------------------------------------------
     * 16. Time Complexity Summary
     * ---------------------------------------------------------------
     *
     * charAt()            -> O(1)
     * substring()         -> O(n)
     * replace()           -> O(n)
     * repeat()            -> O(n)
     * equalsIgnoreCase()  -> O(n)
     * compareTo()         -> O(n)
     * indexOf()           -> O(n)
     * lastIndexOf()       -> O(n)
     * join()              -> O(total length)
     *
     * ---------------------------------------------------------------
     * 17. Real-Time SDET Usage
     * ---------------------------------------------------------------
     * String operations are used in almost every automation framework.
     *
     * Examples:
     *
     * ✔ Validate Page Titles
     * ✔ Validate URLs
     * ✔ Read Configuration Files
     * ✔ Parse JSON/XML
     * ✔ Read Excel Data
     * ✔ Build Dynamic XPath
     * ✔ Build CSS Selectors
     * ✔ Validate API Responses
     * ✔ Generate SQL Queries
     * ✔ Generate Reports
     * ✔ Validate Logs
     *
     * ---------------------------------------------------------------
     * 18. Frequently Asked Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Why is String immutable?
     *
     * ✔ Security
     * ✔ Thread Safety
     * ✔ String Pool Optimization
     * ✔ HashCode Caching
     *
     * ---------------------------------------------------------------
     *
     * Q2. Difference between isBlank() and isEmpty()?
     *
     * isEmpty()
     * Checks length == 0.
     *
     * isBlank()
     * Checks only whitespace.
     *
     * ---------------------------------------------------------------
     *
     * Q3. Difference between equals() and equalsIgnoreCase()?
     *
     * equals()
     * Case Sensitive.
     *
     * equalsIgnoreCase()
     * Case Insensitive.
     *
     * ---------------------------------------------------------------
     *
     * Q4. Which String methods were introduced in Java 11?
     *
     * ✔ isBlank()
     * ✔ repeat()
     * ✔ lines()
     *
     * ---------------------------------------------------------------
     * 19. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Prefer equalsIgnoreCase() when case does not matter.
     *
     * ✔ Always validate index before using charAt().
     *
     * ✔ Use isBlank() instead of trim().isEmpty() in Java 11+.
     *
     * ✔ Use StringBuilder instead of concat() inside loops.
     *
     * ✔ Avoid unnecessary String object creation.
     *
     * ✔ Keep String manipulation methods small and reusable.
     *
     * ===============================================================
     */

}