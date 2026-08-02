package javapractice.ex_16_Arrays;

public class Lab149_Arrays {

    public static void main(String[] args) {

        //======================================================================
        // Primitive Variable
        // Concept:
        // A primitive variable stores a single value.
        //======================================================================

        System.out.println("========== Primitive Variable ==========");

        int number = 10;

        System.out.println("Number : " + number);


        //======================================================================
        // Array Initialization using Array Literal
        //======================================================================

        System.out.println("\n========== Integer Array ==========");

        int[] marks = {91, 90, 51, 100, 91, 92, 89};
        int[] marks2 = {91, 90, 51, 100, 91, 92, 89};

        System.out.println("marks Length  : " + marks.length);
        System.out.println("marks2 Length : " + marks2.length);


        //======================================================================
        // Boolean Array
        //======================================================================

        System.out.println("\n========== Boolean Array ==========");

        boolean[] marriedPeople = {true, true, false};

        System.out.println(marriedPeople[0]);
        System.out.println(marriedPeople[1]);
        System.out.println(marriedPeople[2]);


        //======================================================================
        // String Array
        //======================================================================

        System.out.println("\n========== String Array ==========");

        String[] names = {"madhu", "lucky", "reddy"};

        for (String item : names) {
            System.out.println(item);
        }

        // Not Allowed
        // String[] names = {"pramod","lucky","dutta",34};


        //======================================================================
        // Creating Array using new Keyword
        //======================================================================

        System.out.println("\n========== Float Array ==========");

        float[] values = new float[3];

        values[0] = 3.14f;
        values[1] = 4.14f;
        values[2] = 5.14f;

        System.out.println(values[0]);
        System.out.println(values[1]);
        System.out.println(values[2]);



        //======================================================================
        // Another Integer Array Example
        //======================================================================

        System.out.println("\n========== Integer Array Example 2 ==========");

        int[] studentMarks = {1, 2, 3, 4, 5, 6};

        System.out.println(studentMarks[0]);



        //======================================================================
        // Dynamic Integer Array
        //======================================================================

        System.out.println("\n========== Dynamic Integer Array ==========");

        int[] markArray1 = new int[5];
        int[] markArray2 = new int[5];

        System.out.println(markArray1[0]); // default value = 0
        System.out.println(markArray2[0]); // default value = 0



        //======================================================================
        // Dynamic String Array
        //======================================================================

        System.out.println("\n========== Dynamic String Array ==========");

        String[] studentNames = new String[3];

        studentNames[0] = "Pramod";
        studentNames[1] = "Amit";
        studentNames[2] = "Yasho";

        System.out.println(studentNames[0]);
        System.out.println(studentNames[1]);
        System.out.println(studentNames[2]);



        //======================================================================
        // Another String Array Example
        //======================================================================

        System.out.println("\n========== Another String Array ==========");

        String[] batchStudents = new String[3];

        batchStudents[0] = "Aditi";
        batchStudents[1] = "Jitin";
        batchStudents[2] = "Nikita";

        System.out.println(batchStudents[0]);
        System.out.println(batchStudents[2]);
        System.out.println(batchStudents[1]);



        //======================================================================
        // Array Traversal
        //======================================================================

        System.out.println("\n========== Array Traversal ==========");

        int[] examMarks = {51, 100, 91, 87, 90};

        System.out.println("Length : " + examMarks.length);

        System.out.println(examMarks[0]);
        System.out.println(examMarks[1]);
        System.out.println(examMarks[2]);
        System.out.println(examMarks[3]);
        System.out.println(examMarks[4]);



        //======================================================================
        // Enhanced For Loop
        //======================================================================

        System.out.println("\n========== Enhanced For Loop ==========");

        for (int mark : examMarks) {

            System.out.println(mark);

        }



        //======================================================================
        // Traditional For Loop
        //======================================================================

        System.out.println("\n========== Traditional For Loop ==========");

        for (int index = 0; index < examMarks.length; index++) {

            System.out.println(examMarks[index]);

        }

    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. Arrays
     * ---------------------------------------------------------------
     * Arrays store multiple values of the same data type.
     *
     * They have:
     * ✔ Fixed Size
     * ✔ Continuous Memory Allocation
     * ✔ Zero-based Indexing
     *
     * ---------------------------------------------------------------
     * 2. Array Creation
     * ---------------------------------------------------------------
     *
     * Static Initialization
     *
     * int[] marks = {90,80,70};
     *
     * Dynamic Initialization
     *
     * int[] marks = new int[5];
     *
     * ---------------------------------------------------------------
     * 3. Default Values
     * ---------------------------------------------------------------
     *
     * int      -> 0
     * float    -> 0.0f
     * double   -> 0.0
     * boolean  -> false
     * String   -> null
     *
     * ---------------------------------------------------------------
     * 4. Enhanced For Loop
     * ---------------------------------------------------------------
     *
     * Best when reading all elements.
     *
     * Does not expose the index.
     *
     * Syntax:
     *
     * for(DataType variable : array)
     *
     * ---------------------------------------------------------------
     * 5. Traditional For Loop
     * ---------------------------------------------------------------
     *
     * Used when index is required.
     *
     * Helpful for:
     *
     * ✔ Updating elements
     * ✔ Reverse traversal
     * ✔ Comparing adjacent values
     *
     * ---------------------------------------------------------------
     * 6. Time Complexity
     * ---------------------------------------------------------------
     *
     * Access by Index  -> O(1)
     * Traversal        -> O(n)
     * Search           -> O(n)
     *
     * ---------------------------------------------------------------
     * 7. Common Exceptions
     * ---------------------------------------------------------------
     *
     * ArrayIndexOutOfBoundsException
     *
     * Occurs when accessing an invalid index.
     *
     * ---------------------------------------------------------------
     * 8. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * Arrays are commonly used for:
     *
     * ✔ Browser Names
     * ✔ Test Data
     * ✔ URLs
     * ✔ Environment Names
     * ✔ Excel Data
     * ✔ API Response Validation
     *
     * Example:
     *
     * String[] browsers =
     * {"chrome","firefox","edge"};
     *
     * ---------------------------------------------------------------
     * 9. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Can arrays grow dynamically?
     *
     * No.
     * Arrays have fixed size.
     *
     * Q2. What is the default value of a String array?
     *
     * null
     *
     * Q3. Difference between traditional for loop and enhanced for loop?
     *
     * Traditional for:
     * ✔ Uses index
     *
     * Enhanced for:
     * ✔ Simpler syntax
     * ✔ Read-only traversal
     *
     * ---------------------------------------------------------------
     * 10. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use meaningful variable names.
     *
     * ✔ Use enhanced for loop for reading arrays.
     *
     * ✔ Use traditional for loop when index is needed.
     *
     * ✔ Always validate array length before accessing elements.
     *
     * ✔ Prefer ArrayList when the collection size needs to change dynamically.
     *
     * ===============================================================
     */
}