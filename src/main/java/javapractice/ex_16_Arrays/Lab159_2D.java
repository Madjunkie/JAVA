package ex_16_Arrays;

public class Lab159_2D {

    public static void main(String[] args) {

        //======================================================================
        // 2D Array - Traditional Initialization
        // Concept:
        // A 2D array represents data in rows and columns.
        // Think of it like an Excel sheet or matrix.
        //======================================================================

        System.out.println("========== 2D Array - Example 1 ==========");

        int[][] array2DOld = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Printing first element
        System.out.println(array2DOld[0][0]); // 1

        // Printing last element
        System.out.println(array2DOld[2][2]); // 9


        //======================================================================
        // Another 2D Array
        //======================================================================

        System.out.println("\n========== 2D Array - Example 2 ==========");

        int[][] array = {
                {10, 20},
                {30, 40},
                {50, 60}
        };

        System.out.println(array[0][0]); //10
        System.out.println(array[2][1]); //60


        //======================================================================
        // Different Matrix Examples
        //======================================================================

        System.out.println("\n========== Different Matrix Types ==========");

        int[][] matrix3x3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] matrix2x2 = {
                {1, 2},
                {3, 4}
        };

        int[][] matrix3x1 = {
                {1},
                {3},
                {5}
        };

        System.out.println("Matrix 3x3 First Element : " + matrix3x3[0][0]);
        System.out.println("Matrix 2x2 Last Element  : " + matrix2x2[1][1]);
        System.out.println("Matrix 3x1 Middle Element: " + matrix3x1[1][0]);


        //======================================================================
        // Traversing a 2D Array
        // Concept:
        // Outer loop -> Rows
        // Inner loop -> Columns
        //======================================================================

        System.out.println("\n========== Traversing 2D Array ==========");

        for (int row = 0; row < matrix3x3.length; row++) {

            for (int column = 0; column < matrix3x3[row].length; column++) {

                System.out.print(matrix3x3[row][column] + " | ");

            }

            System.out.println();
        }


        //======================================================================
        // 3D Array
        // Concept:
        // A 3D Array is a collection of multiple 2D arrays.
        // It represents Layers -> Rows -> Columns.
        //======================================================================

        System.out.println("\n========== 3D Array ==========");

        int[][][] array3D = {

                {
                        {1, 2, 3},
                        {4, 5, 6}
                },

                {
                        {7, 8, 9},
                        {10, 11, 12}
                }

        };

        // Accessing an element
        System.out.println("Element at array3D[1][0][2] : "
                + array3D[1][0][2]); //9

    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. What is a 2D Array?
     * ---------------------------------------------------------------
     * A 2D array stores data in rows and columns.
     *
     * Syntax:
     * int[][] matrix = new int[3][3];
     *
     * Think of it like:
     *
     * Row 0 -> 1 2 3
     * Row 1 -> 4 5 6
     * Row 2 -> 7 8 9
     *
     * Access:
     * matrix[row][column]
     *
     * ---------------------------------------------------------------
     * 2. Traversing a 2D Array
     * ---------------------------------------------------------------
     * Nested loops are required.
     *
     * Outer Loop:
     * Iterates through rows.
     *
     * Inner Loop:
     * Iterates through columns.
     *
     * Time Complexity:
     * O(rows × columns)
     *
     * ---------------------------------------------------------------
     * 3. What is a 3D Array?
     * ---------------------------------------------------------------
     * A 3D array consists of multiple 2D arrays.
     *
     * Structure:
     *
     * Layer
     *   ├── Row
     *   │     └── Column
     *
     * Access:
     * array[layer][row][column]
     *
     * ---------------------------------------------------------------
     * 4. Real-Time SDET Usage
     * ---------------------------------------------------------------
     * Arrays are commonly used for:
     *
     * ✔ Reading Excel Data
     * ✔ Data Driven Testing
     * ✔ API Response Validation
     * ✔ Matrix Calculations
     * ✔ Test Data Storage
     * ✔ CSV Parsing
     * ✔ JSON Data Conversion
     *
     * ---------------------------------------------------------------
     * 5. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Difference between 1D and 2D Array?
     *
     * 1D:
     * Stores data in a single row.
     *
     * 2D:
     * Stores data in rows and columns.
     *
     * ---------------------------------------------------------------
     *
     * Q2. Why use nested loops?
     *
     * Because each row contains multiple columns,
     * requiring an outer loop for rows and an inner
     * loop for columns.
     *
     * ---------------------------------------------------------------
     *
     * Q3. What is matrix.length?
     *
     * Returns the number of rows.
     *
     * matrix[row].length
     *
     * Returns the number of columns in that row.
     *
     * ---------------------------------------------------------------
     * 6. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use meaningful variable names such as row and column.
     *
     * ✔ Avoid duplicate variable names in the same scope.
     *
     * ✔ Always use matrix.length and matrix[row].length instead of hardcoded values.
     *
     * ✔ Prefer enhanced for-loops when index values are not required.
     *
     * ✔ Use nested loops only when traversing multidimensional arrays.
     *
     * ===============================================================
     */
}