package javapractice.ex_14_Strings;

public class Lab141_String_Comparison {
    public static void main(String[] args) {

        String s1 = "Hello";
        String s4 = "Hello";

        String s2 = new String("Hello");
        String s3 = new String("Hello");
        String s5 = new String("hello");

        // == Comparsion - String check the ref in String.

        System.out.println("compare " + (s1 == s3));
        System.out.println("compare " + (s1 == s2));
        System.out.println("compare " + (s2 == s3));

        System.out.println("compare " + (s1 == s4));
        System.out.println("compare " + (s3 == s5));

        // equals ( content) -> value
        System.out.println("equals " + s1.equals(s2));
        System.out.println("equals " + s1.equals(s3));
        System.out.println("equals " + s3.equals(s5));
        System.out.println("equalsIgnoreCase " + s3.equalsIgnoreCase(s5));










    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. Purpose of this Example
     * ---------------------------------------------------------------
     * This program demonstrates different ways of comparing Strings
     * in Java.
     *
     * It explains:
     *
     * ✔ == Operator
     * ✔ equals()
     * ✔ equalsIgnoreCase()
     * ✔ String Constant Pool (SCP)
     * ✔ Heap Memory
     *
     * ---------------------------------------------------------------
     * 2. String Constant Pool (SCP)
     * ---------------------------------------------------------------
     * String literals are stored inside the
     * String Constant Pool.
     *
     * Example:
     *
     * String s1 = "Hello";
     * String s2 = "Hello";
     *
     * Java creates only ONE object.
     *
     * Both variables point to the same memory location.
     *
     * Therefore:
     *
     * s1 == s2
     *
     * returns true.
     *
     * ---------------------------------------------------------------
     * 3. String Objects using new Keyword
     * ---------------------------------------------------------------
     *
     * Example:
     *
     * String s3 = new String("Hello");
     * String s4 = new String("Hello");
     *
     * Java creates separate objects in Heap Memory.
     *
     * Therefore:
     *
     * s3 == s4
     *
     * returns false.
     *
     * Although their contents are the same,
     * their memory references are different.
     *
     * ---------------------------------------------------------------
     * 4. == Operator
     * ---------------------------------------------------------------
     *
     * == compares OBJECT REFERENCES.
     *
     * It checks whether both variables
     * point to the same object in memory.
     *
     * It DOES NOT compare String values.
     *
     * Example:
     *
     * String s1 = "Hello";
     * String s2 = "Hello";
     *
     * s1 == s2
     *
     * returns true.
     *
     * ---------------------------------------------------------------
     * 5. equals()
     * ---------------------------------------------------------------
     *
     * equals() compares the CONTENT
     * of two String objects.
     *
     * It ignores memory locations.
     *
     * Example:
     *
     * String s1 = "Hello";
     * String s2 = new String("Hello");
     *
     * s1.equals(s2)
     *
     * returns true.
     *
     * ---------------------------------------------------------------
     * 6. equalsIgnoreCase()
     * ---------------------------------------------------------------
     *
     * Performs case-insensitive comparison.
     *
     * Example:
     *
     * "Hello".equalsIgnoreCase("hello")
     *
     * returns true.
     *
     * Very useful while validating:
     *
     * ✔ Browser Names
     * ✔ Environment Names
     * ✔ API Status
     * ✔ User Roles
     *
     * ---------------------------------------------------------------
     * 7. Memory Representation
     * ---------------------------------------------------------------
     *
     * String s1 = "Hello";
     * String s4 = "Hello";
     *
     *             SCP
     *        +-----------+
     * s1 --->|  Hello    |<--- s4
     *        +-----------+
     *
     * ---------------------------------------------------------------
     *
     * String s2 = new String("Hello");
     * String s3 = new String("Hello");
     *
     *            Heap Memory
     *
     *      +-----------+
     * s2-->|  Hello    |
     *      +-----------+
     *
     *      +-----------+
     * s3-->|  Hello    |
     *      +-----------+
     *
     * ---------------------------------------------------------------
     * 8. Output Explanation
     * ---------------------------------------------------------------
     *
     * s1 == s3
     * false
     *
     * Literal vs Heap Object.
     *
     * ---------------------------------------------------------------
     *
     * s1 == s2
     * false
     *
     * Different memory references.
     *
     * ---------------------------------------------------------------
     *
     * s2 == s3
     * false
     *
     * Both are different Heap Objects.
     *
     * ---------------------------------------------------------------
     *
     * s1 == s4
     * true
     *
     * Both refer to the same SCP object.
     *
     * ---------------------------------------------------------------
     *
     * s3 == s5
     * false
     *
     * Different Heap Objects.
     *
     * ---------------------------------------------------------------
     *
     * s1.equals(s2)
     * true
     *
     * Same content.
     *
     * ---------------------------------------------------------------
     *
     * s1.equals(s3)
     * true
     *
     * Same content.
     *
     * ---------------------------------------------------------------
     *
     * s3.equals(s5)
     * false
     *
     * Case-sensitive comparison.
     *
     * ---------------------------------------------------------------
     *
     * s3.equalsIgnoreCase(s5)
     * true
     *
     * Case-insensitive comparison.
     *
     * ---------------------------------------------------------------
     * 9. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * String comparison is one of the most common operations
     * in automation frameworks.
     *
     * Examples:
     *
     * ✔ Validate Page Titles
     *
     * ✔ Compare Expected vs Actual Text
     *
     * ✔ Validate Browser Names
     *
     * ✔ Compare API Responses
     *
     * ✔ Validate Environment Names
     *
     * ✔ Verify Database Values
     *
     * ✔ Verify File Contents
     *
     * ✔ Verify Excel Data
     *
     * ---------------------------------------------------------------
     * 10. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Difference between == and equals()?
     *
     * ==
     * Compares Memory References.
     *
     * equals()
     * Compares String Contents.
     *
     * ---------------------------------------------------------------
     *
     * Q2. Why does s1 == s2 return false?
     *
     * Because one object is in SCP and the other
     * is in Heap Memory.
     *
     * ---------------------------------------------------------------
     *
     * Q3. Why does equals() return true?
     *
     * Because it compares the actual String values,
     * not memory addresses.
     *
     * ---------------------------------------------------------------
     *
     * Q4. When should equalsIgnoreCase() be used?
     *
     * Whenever comparison should ignore
     * uppercase and lowercase differences.
     *
     * ---------------------------------------------------------------
     *
     * Q5. Which comparison should be used in Selenium?
     *
     * Always use equals() or equalsIgnoreCase()
     * for validating UI text, URLs, titles,
     * API responses and database values.
     *
     * Never use == for content comparison.
     *
     * ---------------------------------------------------------------
     * 11. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use equals() for String value comparison.
     *
     * ✔ Use equalsIgnoreCase() when case sensitivity
     * is not required.
     *
     * ✔ Avoid using == for comparing String values.
     *
     * ✔ Prefer String literals whenever possible
     * to utilize the String Constant Pool.
     *
     * ✔ Understand SCP and Heap Memory,
     * as they are among the most frequently
     * asked Java interview topics.
     *
     * ===============================================================
     */

}
