package javapractice.ex_15_StringBuffer_Builder_StringFunctions;

public class Lab144_StringBuilder_Vs_Buffer {

    public static void main(String[] args) {

        //======================================================================
        // String
        // Concept:
        // String is an immutable object in Java.
        // Once created, its value cannot be changed.
        // Any modification creates a NEW String object.
        //
        // Memory:
        // - String Literal is stored in the String Constant Pool (SCP).
        // - String Object (new String()) is stored in Heap Memory.
        //
        // Usage:
        // Around 90% of Java applications use String because most text
        // values are read-only.
        //======================================================================

        System.out.println("========== String ==========");

        // String Literal (Stored in String Constant Pool)
        String s0 = "Pramod";

        // String Object (Stored in Heap Memory)
        String s1 = new String("Pramod");

        System.out.println("String Literal : " + s0);
        System.out.println("String Object  : " + s1);



        //======================================================================
        // StringBuffer
        // Concept:
        // StringBuffer is a mutable sequence of characters.
        // Mutable means the existing object is modified instead of
        // creating a new object.
        //
        // StringBuffer is Thread-Safe because all important methods
        // are synchronized.
        //
        // Suitable for Multi-threaded applications.
        //======================================================================

        System.out.println("\n========== StringBuffer ==========");

        StringBuffer stringBuffer = new StringBuffer("Pramod");

        System.out.println("Original Value : " + stringBuffer);

        // reverse() modifies the same object.
        stringBuffer.reverse();

        System.out.println("After Reverse  : " + stringBuffer);



        //======================================================================
        // StringBuilder
        // Concept:
        // StringBuilder is also mutable.
        // It modifies the existing object.
        //
        // Unlike StringBuffer,
        // StringBuilder is NOT synchronized.
        //
        // Therefore,
        // StringBuilder is NOT Thread-Safe.
        //
        // Since synchronization is removed,
        // it performs faster than StringBuffer.
        //
        // Suitable for Single-threaded applications.
        //======================================================================

        System.out.println("\n========== StringBuilder ==========");

        StringBuilder stringBuilder = new StringBuilder("Pramod");

        System.out.println("Original Value : " + stringBuilder);

        stringBuilder.reverse();

        System.out.println("After Reverse  : " + stringBuilder);



        //======================================================================
        // reverse()
        // Concept:
        // reverse() reverses all characters present in the object.
        //
        // Available only in:
        // ✔ StringBuffer
        // ✔ StringBuilder
        //
        // Not available in String because String is immutable.
        //======================================================================

        System.out.println("\n========== reverse() Example ==========");

        StringBuffer bufferExample = new StringBuffer("Java");

        System.out.println("Before Reverse : " + bufferExample);

        bufferExample.reverse();

        System.out.println("After Reverse  : " + bufferExample);


        StringBuilder builderExample = new StringBuilder("Selenium");

        System.out.println("\nBefore Reverse : " + builderExample);

        builderExample.reverse();

        System.out.println("After Reverse  : " + builderExample);



        //======================================================================
        // Interview Summary
        //======================================================================

        System.out.println("\n========== Interview Summary ==========");

        System.out.println("String        -> Immutable");
        System.out.println("StringBuffer  -> Mutable + Thread Safe");
        System.out.println("StringBuilder -> Mutable + Faster + Not Thread Safe");
    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. String
     * ---------------------------------------------------------------
     * String is an Immutable class in Java.
     *
     * Once a String object is created, its value cannot be changed.
     *
     * Any modification operation such as:
     *
     * concat()
     * replace()
     * substring()
     * toUpperCase()
     *
     * creates a NEW String object.
     *
     * Original String always remains unchanged.
     *
     * Memory:
     *
     * String Literal
     * Stored inside String Constant Pool (SCP)
     *
     * new String()
     * Stored inside Heap Memory
     *
     * Suitable for:
     *
     * ✔ URLs
     * ✔ Browser Names
     * ✔ API Endpoints
     * ✔ Test Data
     * ✔ Locators
     * ✔ Configuration Values
     *
     * ---------------------------------------------------------------
     * 2. StringBuffer
     * ---------------------------------------------------------------
     * StringBuffer is Mutable.
     *
     * Mutable means the existing object is modified
     * instead of creating a new object.
     *
     * Methods are synchronized.
     *
     * Therefore,
     * StringBuffer is Thread Safe.
     *
     * Suitable for Multi-threaded Applications.
     *
     * Examples:
     *
     * Banking Applications
     * Payment Systems
     * Ticket Booking Systems
     *
     * ---------------------------------------------------------------
     * 3. StringBuilder
     * ---------------------------------------------------------------
     * StringBuilder is also Mutable.
     *
     * Existing object gets modified.
     *
     * Methods are NOT synchronized.
     *
     * Therefore,
     * StringBuilder is NOT Thread Safe.
     *
     * Because synchronization is removed,
     * StringBuilder performs faster than StringBuffer.
     *
     * Suitable for:
     *
     * ✔ Single Threaded Applications
     * ✔ Selenium Automation
     * ✔ API Automation
     * ✔ Dynamic Report Generation
     * ✔ JSON Payload Creation
     * ✔ Dynamic XPath Creation
     *
     * ---------------------------------------------------------------
     * 4. reverse()
     * ---------------------------------------------------------------
     * reverse() reverses the sequence of characters.
     *
     * Available in:
     *
     * ✔ StringBuffer
     * ✔ StringBuilder
     *
     * Not available in String because
     * String is Immutable.
     *
     * Time Complexity:
     * O(n)
     *
     * ---------------------------------------------------------------
     * 5. Memory Representation
     * ---------------------------------------------------------------
     *
     * String
     *
     * String s = "Java";
     *
     *      SCP
     * +-----------+
     * |   Java    |
     * +-----------+
     *
     * ---------------------------------------------------------------
     *
     * StringBuilder sb =
     * new StringBuilder("Java");
     *
     * Heap Memory
     *
     * +------------------+
     * |      Java        |
     * +------------------+
     *
     * reverse()
     *
     * +------------------+
     * |      avaJ        |
     * +------------------+
     *
     * Same object gets modified.
     *
     * ---------------------------------------------------------------
     * 6. Time Complexity
     * ---------------------------------------------------------------
     *
     * String Concatenation
     * O(n)
     *
     * reverse()
     * O(n)
     *
     * append()
     * O(1)
     *
     * insert()
     * O(n)
     *
     * delete()
     * O(n)
     *
     * ---------------------------------------------------------------
     * 7. String vs StringBuffer vs StringBuilder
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
     * StringBuffer
     * ------------
     * Mutable
     * Thread Safe
     * Synchronized
     * Slower
     *
     * ---------------------------------------------------------------
     *
     * StringBuilder
     * -------------
     * Mutable
     * Not Thread Safe
     * Not Synchronized
     * Fastest
     *
     * ---------------------------------------------------------------
     * 8. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * String
     *
     * ✔ Read Config.properties
     * ✔ Compare Browser Names
     * ✔ Validate Page Titles
     * ✔ Validate URLs
     * ✔ Compare API Responses
     *
     * ---------------------------------------------------------------
     *
     * StringBuilder
     *
     * ✔ Build Dynamic XPath
     * ✔ Build CSS Selectors
     * ✔ Create JSON Payloads
     * ✔ Build SQL Queries
     * ✔ Generate Reports
     * ✔ Generate Log Messages
     *
     * ---------------------------------------------------------------
     *
     * StringBuffer
     *
     * Rarely used in Selenium Automation.
     *
     * Mostly used when
     * multiple threads modify the same object.
     *
     * ---------------------------------------------------------------
     * 9. Frequently Asked Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Difference between String and StringBuilder?
     *
     * String
     * Immutable
     *
     * StringBuilder
     * Mutable
     *
     * ---------------------------------------------------------------
     *
     * Q2. Difference between StringBuilder and StringBuffer?
     *
     * StringBuilder
     * Not Thread Safe
     * Faster
     *
     * StringBuffer
     * Thread Safe
     * Synchronized
     * Slightly Slower
     *
     * ---------------------------------------------------------------
     *
     * Q3. Why is StringBuilder faster?
     *
     * Because methods are not synchronized.
     *
     * ---------------------------------------------------------------
     *
     * Q4. Why is String immutable?
     *
     * ✔ Security
     * ✔ Thread Safety
     * ✔ String Pool Optimization
     * ✔ HashCode Caching
     *
     * ---------------------------------------------------------------
     *
     * Q5. Which class should be used inside loops?
     *
     * StringBuilder
     *
     * Because repeated String concatenation
     * creates unnecessary objects.
     *
     * ---------------------------------------------------------------
     * 10. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use String for constant or read-only values.
     *
     * ✔ Use StringBuilder when performing
     * multiple String modifications.
     *
     * ✔ Use StringBuffer only when
     * thread safety is required.
     *
     * ✔ Avoid String concatenation inside loops.
     *
     * ✔ Prefer StringBuilder while creating
     * JSON payloads and dynamic locators.
     *
     * ✔ Remember:
     *
     * String
     * -> Immutable
     *
     * StringBuffer
     * -> Mutable + Thread Safe
     *
     * StringBuilder
     * -> Mutable + Fast + Not Thread Safe
     *
     * ===============================================================
     */
}
