package ex_14_Strings;

public class Lab136_String_Creation {

    public static void main(String[] args) {

        //======================================================================
        // String Creation using String Literal
        // Concept:
        // A String Literal is created using double quotes (" ").
        //
        // Java stores String Literals inside the
        // String Constant Pool (SCP).
        //
        // If another String with the same value already exists,
        // Java reuses the existing object instead of creating a new one.
        //
        // This helps in memory optimization.
        //======================================================================

        System.out.println("========== String Literal ==========");

        String s1 = "madhu";

        System.out.println("String Literal : " + s1);



        //======================================================================
        // String Creation using new Keyword
        // Concept:
        // Using the 'new' keyword always creates a NEW String object
        // inside the Heap Memory (Object Area),
        // even if another String with the same value already exists.
        //
        // This does not reuse the String Constant Pool object.
        //======================================================================

        System.out.println("\n========== String Object ==========");

        String s2 = new String("madhu");

        System.out.println("String Object : " + s2);



        //======================================================================
        // Comparing References
        // Concept:
        // == compares object references (memory locations),
        // not the actual content.
        //======================================================================

        System.out.println("\n========== Reference Comparison (==) ==========");

        System.out.println(s1 == s2);



        //======================================================================
        // Comparing Contents
        // Concept:
        // equals() compares the actual contents (values)
        // of two String objects.
        //======================================================================

        System.out.println("\n========== Content Comparison (equals()) ==========");

        System.out.println(s1.equals(s2));



        //======================================================================
        // Senior SDET Concepts
        //======================================================================

        /*
         * ===================== Senior SDET Concepts =====================
         *
         * 1. String Creation
         * ---------------------------------------------------------------
         * Java provides two ways to create String objects.
         *
         * 1. String Literal
         * 2. Using new Keyword
         *
         * ---------------------------------------------------------------
         * 2. String Literal
         * ---------------------------------------------------------------
         * Example:
         *
         * String s1 = "madhu";
         *
         * Stored inside the String Constant Pool (SCP).
         *
         * If the same String already exists,
         * Java reuses the existing object.
         *
         * Memory Efficient.
         *
         * Example:
         *
         * String s1 = "Java";
         * String s2 = "Java";
         *
         * Only ONE object is created in SCP.
         *
         * s1 and s2 point to the same object.
         *
         * ---------------------------------------------------------------
         * 3. String Object using new
         * ---------------------------------------------------------------
         * Example:
         *
         * String s = new String("Java");
         *
         * Java creates:
         *
         * ✔ One object in SCP (if not already present)
         * ✔ One object in Heap Memory
         *
         * Every call to new String()
         * creates a separate Heap object.
         *
         * ---------------------------------------------------------------
         * 4. String Constant Pool (SCP)
         * ---------------------------------------------------------------
         * SCP is a special memory area inside Heap.
         *
         * Purpose:
         *
         * ✔ Memory Optimization
         * ✔ Avoid Duplicate String Objects
         * ✔ Improve Performance
         *
         * Example:
         *
         * String a = "Java";
         * String b = "Java";
         *
         * Both variables point to the same SCP object.
         *
         * ---------------------------------------------------------------
         * 5. Heap Memory (Object Area)
         * ---------------------------------------------------------------
         * Objects created using new keyword
         * are stored in Heap Memory.
         *
         * Example:
         *
         * new String("Java");
         *
         * Always creates a new object.
         *
         * ---------------------------------------------------------------
         * 6. == vs equals()
         * ---------------------------------------------------------------
         *
         * ==
         * --
         * Compares Memory References.
         *
         * Returns:
         *
         * true -> Same Object
         * false -> Different Objects
         *
         * ---------------------------------------------------------------
         *
         * equals()
         * --------
         * Compares String Contents.
         *
         * Returns:
         *
         * true -> Same Text
         * false -> Different Text
         *
         * ---------------------------------------------------------------
         * 7. Memory Representation
         * ---------------------------------------------------------------
         *
         * String s1 = "madhu";
         *
         *            SCP
         *        +---------+
         * s1 --->| madhu   |
         *        +---------+
         *
         * ---------------------------------------------------------------
         *
         * String s2 = new String("madhu");
         *
         *             SCP                  Heap
         *         +---------+          +---------+
         *         | madhu   |          | madhu   |
         *         +---------+          +---------+
         *                                  ^
         *                                  |
         *                                 s2
         *
         * ---------------------------------------------------------------
         * 8. Real-Time SDET Usage
         * ---------------------------------------------------------------
         * Strings are used extensively in Automation Frameworks.
         *
         * Examples:
         *
         * ✔ URLs
         * ✔ Browser Names
         * ✔ Environment Names
         * ✔ API Endpoints
         * ✔ JSON Payloads
         * ✔ XPath
         * ✔ CSS Selectors
         * ✔ SQL Queries
         * ✔ File Paths
         * ✔ Configuration Values
         *
         * Understanding SCP helps optimize memory usage
         * in long-running automation frameworks.
         *
         * ---------------------------------------------------------------
         * 9. Interview Questions
         * ---------------------------------------------------------------
         *
         * Q1. Difference between
         * String Literal and new String()?
         *
         * String Literal
         * ✔ Stored in SCP
         * ✔ Reuses existing object
         * ✔ Memory Efficient
         *
         * new String()
         * ✔ Stored in Heap
         * ✔ Always creates new object
         *
         * ---------------------------------------------------------------
         *
         * Q2. What is String Constant Pool?
         *
         * A special memory area used to store
         * unique String literals.
         *
         * ---------------------------------------------------------------
         *
         * Q3. Difference between == and equals()?
         *
         * ==
         * Compares references.
         *
         * equals()
         * Compares values.
         *
         * ---------------------------------------------------------------
         *
         * Q4. Why is String Constant Pool used?
         *
         * ✔ Reduce Memory Usage
         * ✔ Improve Performance
         * ✔ Avoid Duplicate Objects
         *
         * ---------------------------------------------------------------
         * 10. Best Practices
         * ---------------------------------------------------------------
         *
         * ✔ Prefer String Literals whenever possible.
         *
         * ✔ Use equals() for comparing String values.
         *
         * ✔ Avoid using == for String content comparison.
         *
         * ✔ Use new String() only when a separate object
         * is specifically required.
         *
         * ✔ Understand SCP, as it is one of the most frequently
         * asked Java interview topics.
         *
         * ===============================================================
         */
    }
}