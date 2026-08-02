package javapractice.ex_15_StringBuffer_Builder_StringFunctions;

public class Lab143_String_Functions {

    public static void main(String[] args) {

        String name = "Sonal";

        //======================================================================
        // length()
        // Concept:
        // Returns the total number of characters present in the String.
        // Return Type: int
        //======================================================================

        System.out.println("========== length() ==========");

        System.out.println(name.length());     // 5


        //======================================================================
        // charAt(int index)
        // Concept:
        // Returns the character at the specified index.
        // Index starts from 0.
        // Throws StringIndexOutOfBoundsException if index is invalid.
        //======================================================================

        System.out.println("\n========== charAt() ==========");

        System.out.println(name.charAt(3));    // a

//        System.out.println(name.charAt(10));
//        Throws:
//        java.lang.StringIndexOutOfBoundsException


        //======================================================================
        // concat()
        // Concept:
        // Appends another String to the current String.
        // Returns a NEW String.
        // Original String remains unchanged.
        //======================================================================

        System.out.println("\n========== concat() ==========");

        System.out.println(name.concat(" Patel"));      // Sonal Patel


        //======================================================================
        // contains()
        // Concept:
        // Checks whether the specified sequence of characters
        // exists inside the String.
        // Returns true or false.
        //======================================================================

        System.out.println("\n========== contains() ==========");

        System.out.println(name.contains("on"));    // true


        //======================================================================
        // equals()
        // Concept:
        // Compares two Strings exactly.
        // Comparison is case-sensitive.
        //======================================================================

        System.out.println("\n========== equals() ==========");

        System.out.println(name.equals("Sonal"));   // true


        //======================================================================
        // equalsIgnoreCase()
        // Concept:
        // Compares two Strings while ignoring uppercase
        // and lowercase differences.
        //======================================================================

        System.out.println("\n========== equalsIgnoreCase() ==========");

        System.out.println(name.equalsIgnoreCase("sonal"));   // true


        //======================================================================
        // indexOf()
        // Concept:
        // Returns the first occurrence of a character or substring.
        // Returns -1 if not found.
        //======================================================================

        System.out.println("\n========== indexOf() ==========");

        System.out.println(name.indexOf('o'));      // 1

        String palindrome = "madam";

        System.out.println(palindrome.indexOf("m"));   // 0


        //======================================================================
        // replace()
        // Concept:
        // Replaces every occurrence of a character
        // or substring with another.
        // Returns a NEW String.
        //======================================================================

        System.out.println("\n========== replace() ==========");

        System.out.println(name.replace('n', 'N'));    // SoNal


        //======================================================================
        // substring(beginIndex, endIndex)
        // Concept:
        // Returns a portion of the String.
        // beginIndex is inclusive.
        // endIndex is exclusive.
        //======================================================================

        System.out.println("\n========== substring() ==========");

        System.out.println(name.substring(1, 3));      // on


        //======================================================================
        // toLowerCase()
        // Concept:
        // Converts all characters into lowercase.
        //======================================================================

        System.out.println("\n========== toLowerCase() ==========");

        System.out.println("SONAL".toLowerCase());      // sonal


        //======================================================================
        // toUpperCase()
        // Concept:
        // Converts all characters into uppercase.
        //======================================================================

        System.out.println("\n========== toUpperCase() ==========");

        System.out.println("sonal".toUpperCase());      // SONAL


        //======================================================================
        // startsWith()
        // Concept:
        // Checks whether the String starts with
        // the specified prefix.
        //======================================================================

        System.out.println("\n========== startsWith() ==========");

        System.out.println(name.startsWith("S"));      // true


        //======================================================================
        // endsWith()
        // Concept:
        // Checks whether the String ends with
        // the specified suffix.
        //======================================================================

        System.out.println("\n========== endsWith() ==========");

        System.out.println(name.endsWith("a"));        // false


        //======================================================================
        // trim()
        // Concept:
        // Removes leading and trailing spaces.
        // Does NOT remove spaces between words.
        //======================================================================

        System.out.println("\n========== trim() ==========");

        String fullName = "     Sonal Harish     ";

        System.out.println(fullName.trim());


        //======================================================================
        // compareTo()
        // Concept:
        // Lexicographically compares two Strings.
        //
        // Returns:
        // 0 -> Equal
        // <0 -> Smaller
        // >0 -> Greater
        //======================================================================

        System.out.println("\n========== compareTo() ==========");

        System.out.println(name.compareTo("Sonal"));    // 0


        //======================================================================
        // StringBuilder
        // Concept:
        // Mutable sequence of characters.
        // Changes happen in the same object.
        // Faster than String when modifying text repeatedly.
        //======================================================================

        System.out.println("\n========== StringBuilder ==========");

        StringBuilder stringBuilder = new StringBuilder("Sonal");

        System.out.println(stringBuilder);      // Sonal


        //======================================================================
        // reverse()
        // Concept:
        // Reverses the contents of StringBuilder.
        // Modifies the same object.
        //======================================================================

        System.out.println("\n========== reverse() ==========");

        stringBuilder.reverse();

        System.out.println(stringBuilder);      // lanoS


        //======================================================================
        // toString()
        // Concept:
        // Converts StringBuilder into a String object.
        //======================================================================

        System.out.println("\n========== toString() ==========");

        StringBuilder sb = new StringBuilder("Hi");

        System.out.println(sb.toString());      // Hi
    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. String Class
     * ---------------------------------------------------------------
     * String is an Immutable class in Java.
     *
     * Every modification operation creates a NEW String object.
     *
     * Examples:
     *
     * ✔ concat()
     * ✔ replace()
     * ✔ substring()
     * ✔ toUpperCase()
     * ✔ toLowerCase()
     *
     * Original String always remains unchanged.
     *
     * ---------------------------------------------------------------
     * 2. Frequently Used String Methods
     * ---------------------------------------------------------------
     *
     * length()
     * --------
     * Returns total number of characters.
     *
     * Time Complexity:
     * O(1)
     *
     * Automation Usage:
     * ✔ Password Length Validation
     * ✔ Input Length Validation
     *
     * ---------------------------------------------------------------
     *
     * charAt()
     * --------
     * Returns character present at specified index.
     *
     * Time Complexity:
     * O(1)
     *
     * Automation Usage:
     * ✔ OTP Validation
     * ✔ Character Verification
     * ✔ Password Rules
     *
     * ---------------------------------------------------------------
     *
     * concat()
     * --------
     * Appends one String to another.
     *
     * Returns a NEW String.
     *
     * Automation Usage:
     * ✔ Dynamic URL Creation
     * ✔ Dynamic XPath
     * ✔ CSS Selector Building
     *
     * ---------------------------------------------------------------
     *
     * contains()
     * ----------
     * Checks whether a substring exists.
     *
     * Returns:
     * true or false
     *
     * Automation Usage:
     * ✔ Verify Success Message
     * ✔ Validate Error Messages
     * ✔ API Response Validation
     *
     * ---------------------------------------------------------------
     *
     * equals()
     * --------
     * Performs Case-Sensitive comparison.
     *
     * Automation Usage:
     * ✔ Validate Exact UI Text
     * ✔ Compare Expected vs Actual Values
     *
     * ---------------------------------------------------------------
     *
     * equalsIgnoreCase()
     * ------------------
     * Ignores uppercase/lowercase differences.
     *
     * Automation Usage:
     * ✔ Browser Name Validation
     * ✔ Environment Validation
     * ✔ Status Comparison
     *
     * ---------------------------------------------------------------
     *
     * indexOf()
     * ---------
     * Returns first occurrence.
     *
     * Returns -1 if not found.
     *
     * Automation Usage:
     * ✔ Parse URLs
     * ✔ Parse File Paths
     * ✔ Locate Delimiters
     *
     * ---------------------------------------------------------------
     *
     * replace()
     * ---------
     * Replaces characters or substrings.
     *
     * Returns a NEW String.
     *
     * Automation Usage:
     * ✔ Remove Spaces
     * ✔ Remove Special Characters
     * ✔ Clean Test Data
     *
     * ---------------------------------------------------------------
     *
     * substring()
     * -----------
     * Extracts part of a String.
     *
     * beginIndex -> Inclusive
     *
     * endIndex -> Exclusive
     *
     * Automation Usage:
     * ✔ Extract Order ID
     * ✔ Extract Tokens
     * ✔ Extract Dates
     *
     * ---------------------------------------------------------------
     *
     * toLowerCase()
     * -------------
     * Converts entire String to lowercase.
     *
     * Useful for Case-Insensitive Validation.
     *
     * ---------------------------------------------------------------
     *
     * toUpperCase()
     * -------------
     * Converts entire String to uppercase.
     *
     * Useful while normalizing text.
     *
     * ---------------------------------------------------------------
     *
     * startsWith()
     * ------------
     * Checks whether String starts with a prefix.
     *
     * Automation Usage:
     * ✔ URL Validation
     * ✔ API Endpoint Validation
     *
     * ---------------------------------------------------------------
     *
     * endsWith()
     * ----------
     * Checks whether String ends with suffix.
     *
     * Automation Usage:
     * ✔ Validate File Extensions
     * ✔ Validate Downloaded Reports
     *
     * ---------------------------------------------------------------
     *
     * trim()
     * ------
     * Removes leading and trailing spaces.
     *
     * Does NOT remove spaces between words.
     *
     * Automation Usage:
     * ✔ User Input Validation
     * ✔ Excel Data Cleanup
     *
     * ---------------------------------------------------------------
     *
     * compareTo()
     * -----------
     * Performs lexicographical comparison.
     *
     * Returns:
     *
     * 0  -> Equal
     * <0 -> Smaller
     * >0 -> Greater
     *
     * ---------------------------------------------------------------
     * 3. StringBuilder
     * ---------------------------------------------------------------
     *
     * StringBuilder is Mutable.
     *
     * Changes occur in the SAME object.
     *
     * Faster than String for multiple modifications.
     *
     * Not Thread Safe.
     *
     * Suitable for:
     *
     * ✔ Single-threaded applications
     * ✔ Automation Frameworks
     * ✔ Dynamic String Construction
     *
     * ---------------------------------------------------------------
     *
     * reverse()
     * ---------
     * Reverses the contents of StringBuilder.
     *
     * Original object is modified.
     *
     * ---------------------------------------------------------------
     *
     * toString()
     * ----------
     * Converts StringBuilder into a String object.
     *
     * Frequently used after performing multiple modifications.
     *
     * ---------------------------------------------------------------
     * 4. String vs StringBuilder
     * ---------------------------------------------------------------
     *
     * String
     * -------
     * Immutable
     * Thread Safe
     * Slower for repeated modifications
     *
     * ---------------------------------------------------------------
     *
     * StringBuilder
     * --------------
     * Mutable
     * Not Thread Safe
     * Faster
     * Memory Efficient
     *
     * ---------------------------------------------------------------
     * 5. Time Complexity
     * ---------------------------------------------------------------
     *
     * length()          -> O(1)
     * charAt()          -> O(1)
     * contains()        -> O(n)
     * replace()         -> O(n)
     * substring()       -> O(n)
     * indexOf()         -> O(n)
     * compareTo()       -> O(n)
     * reverse()         -> O(n)
     * trim()            -> O(n)
     *
     * ---------------------------------------------------------------
     * 6. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * String methods are used in almost every automation framework.
     *
     * Examples:
     *
     * ✔ Page Title Validation
     * ✔ URL Validation
     * ✔ API Response Validation
     * ✔ JSON Parsing
     * ✔ XML Parsing
     * ✔ XPath Generation
     * ✔ CSS Selector Generation
     * ✔ Report Generation
     * ✔ Log Processing
     * ✔ Dynamic Test Data
     *
     * StringBuilder is commonly used while:
     *
     * ✔ Building JSON Payloads
     * ✔ Creating SQL Queries
     * ✔ Generating Dynamic Reports
     * ✔ Constructing Large Strings
     *
     * ---------------------------------------------------------------
     * 7. Frequently Asked Interview Questions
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
     * Q2. Difference between String and StringBuilder?
     *
     * String
     * Immutable
     *
     * StringBuilder
     * Mutable
     *
     * ---------------------------------------------------------------
     *
     * Q3. When should StringBuilder be preferred?
     *
     * Whenever multiple String modifications are required.
     *
     * Especially inside loops.
     *
     * ---------------------------------------------------------------
     *
     * Q4. Difference between contains() and equals()?
     *
     * contains()
     * Checks partial text.
     *
     * equals()
     * Checks complete text.
     *
     * ---------------------------------------------------------------
     *
     * Q5. Difference between startsWith() and contains()?
     *
     * startsWith()
     * Checks only the beginning.
     *
     * contains()
     * Checks anywhere inside the String.
     *
     * ---------------------------------------------------------------
     * 8. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Prefer StringBuilder for repeated modifications.
     *
     * ✔ Use equals() instead of == for String comparison.
     *
     * ✔ Validate index before using charAt().
     *
     * ✔ Use trim() before validating user inputs.
     *
     * ✔ Use meaningful variable names.
     *
     * ✔ Avoid excessive String concatenation inside loops.
     *
     * ✔ Keep String operations reusable inside utility methods.
     *
     * ===============================================================
     */


}