package javapractice.ex_11_While;

public class Lab115_While {

    public static void main(String[] args) {

        //======================================================================
        // while Loop
        // Concept:
        // A while loop repeatedly executes a block of code
        // as long as the given condition evaluates to true.
        //
        // Syntax:
        // Initialization
        // while(condition){
        //      // Code
        //      Updation
        // }
        //
        // Best suited when the number of iterations is unknown.
        //======================================================================

        System.out.println("========== while Loop (0 to 9) ==========");

        int i = 0; // Initialization

        while (i < 10) { // Condition

            System.out.println(i);

            i++; // Updation
        }



        //======================================================================
        // for Loop
        // Concept:
        // for loop combines Initialization, Condition and Updation
        // into a single statement.
        //
        // Best suited when the number of iterations is known.
        //======================================================================

        System.out.println("\n========== for Loop (0 to 9) ==========");

        for (int j = 0; j < 10; j++) {

            System.out.println(j);

        }



        //======================================================================
        // while Loop Example
        // Concept:
        // Demonstrates executing a statement multiple times
        // until the condition becomes false.
        //======================================================================

        System.out.println("\n========== while Loop Example ==========");

        int modi = 1;

        while (modi <= 15) {

            System.out.println("Modi will do 15 years");

            modi++;
        }



        //======================================================================
        // while Loop - Condition False Initially
        // Concept:
        // If the condition is false during the first check,
        // the loop body never executes.
        //
        // This is called Zero Iteration.
        //======================================================================

        System.out.println("\n========== Zero Iteration Example ==========");

        int a = 0;

        while (a > 0) {

            System.out.println("Enter");

            System.out.println(a);

            a++;
        }

        System.out.println("Loop did not execute because condition was false.");



        //======================================================================
        // Factorial using while Loop
        // Concept:
        // Factorial of a number:
        //
        // 5! = 5 × 4 × 3 × 2 × 1
        //    = 120
        //
        // Logic:
        // Multiply the current factorial value
        // with the current counter value.
        //======================================================================

        System.out.println("\n========== Factorial Example ==========");

        int num1 = 5;

        int fact = 1;

        int c = 1;

        while (c <= num1) {

            fact = fact * c;

            c++;
        }

        System.out.println("Factorial of " + num1 + " = " + fact);



        //======================================================================
        // Senior SDET Concepts
        //======================================================================

        /*
         * ===================== Senior SDET Concepts =====================
         *
         * 1. while Loop
         * ---------------------------------------------------------------
         * A while loop executes as long as the condition is true.
         *
         * Syntax:
         *
         * Initialization;
         *
         * while(condition){
         *
         *      // Code
         *
         *      Updation;
         * }
         *
         * Execution Flow:
         *
         * Initialization
         *        ↓
         *   Condition Check
         *        ↓
         *     true
         *        ↓
         *   Execute Body
         *        ↓
         *    Updation
         *        ↓
         *   Condition Again
         *
         * Stops when condition becomes false.
         *
         * ---------------------------------------------------------------
         * 2. while vs for Loop
         * ---------------------------------------------------------------
         * while Loop
         * ✔ Unknown number of iterations.
         * ✔ Reads better for conditional execution.
         *
         * for Loop
         * ✔ Known number of iterations.
         * ✔ Compact syntax.
         *
         * ---------------------------------------------------------------
         * 3. Zero Iteration
         * ---------------------------------------------------------------
         * If the condition is false initially,
         * while loop never executes.
         *
         * Example:
         *
         * int a = 0;
         *
         * while(a > 0)
         *
         * Loop executes 0 times.
         *
         * ---------------------------------------------------------------
         * 4. Infinite while Loop
         * ---------------------------------------------------------------
         * Example:
         *
         * while(true){
         *
         * }
         *
         * Runs forever until break statement
         * or application termination.
         *
         * ---------------------------------------------------------------
         * 5. Factorial Logic
         * ---------------------------------------------------------------
         * Formula:
         *
         * n! = n × (n-1) × (n-2)...1
         *
         * Example:
         *
         * 5! = 120
         *
         * Frequently asked interview program.
         *
         * ---------------------------------------------------------------
         * 6. Time Complexity
         * ---------------------------------------------------------------
         * while Loop
         *
         * O(n)
         *
         * Factorial Loop
         *
         * O(n)
         *
         * ---------------------------------------------------------------
         * 7. Common Mistakes
         * ---------------------------------------------------------------
         * ❌ Forgetting updation.
         *      Causes Infinite Loop.
         *
         * ❌ Wrong loop condition.
         *
         * ❌ Updating wrong variable.
         *
         * ❌ Off-by-One Errors.
         *
         * ---------------------------------------------------------------
         * 8. Real-Time SDET Usage
         * ---------------------------------------------------------------
         * while loops are commonly used for:
         *
         * ✔ Waiting for API Response
         * ✔ Polling Database Records
         * ✔ Retry Mechanism
         * ✔ Dynamic Page Loading
         * ✔ File Reading
         * ✔ Queue Processing
         * ✔ Reading Streams
         *
         * Example:
         *
         * while(driver.findElements(locator).isEmpty()){
         *
         *      Thread.sleep(500);
         *
         * }
         *
         * ---------------------------------------------------------------
         * 9. Interview Questions
         * ---------------------------------------------------------------
         * Q1. Difference between while and for loop?
         *
         * Answer:
         *
         * while -> Unknown iterations.
         *
         * for -> Known iterations.
         *
         * ---------------------------------------------------------------
         *
         * Q2. Can while loop execute zero times?
         *
         * Yes.
         *
         * If condition is false initially.
         *
         * ---------------------------------------------------------------
         *
         * Q3. Can while loop become infinite?
         *
         * Yes.
         *
         * Missing updation or always true condition.
         *
         * Example:
         *
         * while(true)
         *
         * ---------------------------------------------------------------
         * 10. Best Practices
         * ---------------------------------------------------------------
         * ✔ Always update the loop variable.
         *
         * ✔ Keep the condition simple.
         *
         * ✔ Avoid complex conditions.
         *
         * ✔ Prefer for loop when iterations are known.
         *
         * ✔ Prefer while loop for retry logic and polling.
         *
         * ===============================================================
         */

    }
}