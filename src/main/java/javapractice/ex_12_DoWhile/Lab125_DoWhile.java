package javapractice.ex_12_DoWhile;

public class Lab125_DoWhile {

    public static void main(String[] args) {

        //======================================================================
        // do-while Loop
        // Concept:
        // A do-while loop executes the code block first and then checks
        // the condition.
        //
        // This guarantees that the loop body executes at least ONE time,
        // regardless of whether the condition is true or false.
        //
        // Syntax:
        //
        // do{
        //      // Code
        // }while(condition);
        //======================================================================

        System.out.println("========== do-while Loop (1 to 9) ==========");

        int a = 1; // Initialization

        do {

            System.out.println(a);

            a++; // Updation

        } while (a < 10); // Condition



        //======================================================================
        // do-while Loop - Condition False Initially
        // Concept:
        // Even though the condition is false,
        // the loop executes ONCE because the condition
        // is checked after executing the loop body.
        //======================================================================

        System.out.println("\n========== do-while Executes At Least Once ==========");

        int number = 0;

        do {

            System.out.println(number);

            // Example:
            // callFunction(number);
            // closeExcel();
            // openExcel();

            number++;

        } while (number < 0);



        //======================================================================
        // Senior SDET Concepts
        //======================================================================

        /*
         * ===================== Senior SDET Concepts =====================
         *
         * 1. do-while Loop
         * ---------------------------------------------------------------
         * A do-while loop is an Exit Controlled Loop.
         *
         * Unlike while and for loops,
         * the condition is checked AFTER executing the loop body.
         *
         * Therefore,
         * the loop executes at least ONE time.
         *
         * ---------------------------------------------------------------
         * 2. Syntax
         * ---------------------------------------------------------------
         *
         * Initialization;
         *
         * do{
         *
         *      // Code
         *
         *      Updation;
         *
         * }while(condition);
         *
         * ---------------------------------------------------------------
         * 3. Execution Flow
         * ---------------------------------------------------------------
         *
         * Initialization
         *        ↓
         * Execute Loop Body
         *        ↓
         * Updation
         *        ↓
         * Condition Check
         *        ↓
         * If true → Repeat
         * If false → Exit
         *
         * ---------------------------------------------------------------
         * 4. while vs do-while
         * ---------------------------------------------------------------
         *
         * while Loop
         * ------------
         * Entry Controlled Loop.
         *
         * Condition checked first.
         *
         * Can execute ZERO times.
         *
         * Example:
         *
         * while(false){
         * }
         *
         * Loop never executes.
         *
         * ---------------------------------------------------------------
         *
         * do-while Loop
         * --------------
         * Exit Controlled Loop.
         *
         * Condition checked last.
         *
         * Executes at least ONE time.
         *
         * Example:
         *
         * do{
         *
         * }while(false);
         *
         * Executes exactly once.
         *
         * ---------------------------------------------------------------
         * 5. Time Complexity
         * ---------------------------------------------------------------
         *
         * O(n)
         *
         * where n is the number of iterations.
         *
         * ---------------------------------------------------------------
         * 6. Common Mistakes
         * ---------------------------------------------------------------
         *
         * ❌ Forgetting the semicolon (;)
         *
         * Example:
         *
         * }while(condition)
         *
         * Correct:
         *
         * }while(condition);
         *
         * ---------------------------------------------------------------
         *
         * ❌ Forgetting updation.
         *
         * Causes Infinite Loop.
         *
         * ---------------------------------------------------------------
         *
         * ❌ Wrong loop condition.
         *
         * Leads to unexpected output.
         *
         * ---------------------------------------------------------------
         * 7. Real-Time SDET Usage
         * ---------------------------------------------------------------
         *
         * do-while is less commonly used than for and while,
         * but it is useful when an action must execute at least once.
         *
         * Examples:
         *
         * ✔ Retry Login Once Before Validation
         *
         * ✔ Execute API Request At Least Once
         *
         * ✔ Read First Record Before Validation
         *
         * ✔ Retry Polling Until Timeout
         *
         * ✔ Processing User Menu Options
         *
         * Example:
         *
         * do{
         *
         *      response = callAPI();
         *
         * }while(response == null);
         *
         * ---------------------------------------------------------------
         * 8. Interview Questions
         * ---------------------------------------------------------------
         *
         * Q1. Difference between while and do-while?
         *
         * while
         * -----
         * Entry Controlled Loop.
         * May execute zero times.
         *
         * do-while
         * --------
         * Exit Controlled Loop.
         * Executes at least one time.
         *
         * ---------------------------------------------------------------
         *
         * Q2. Why does do-while execute once even if the condition is false?
         *
         * Because the condition is evaluated after
         * executing the loop body.
         *
         * ---------------------------------------------------------------
         *
         * Q3. Which loop is preferred in automation?
         *
         * Generally,
         * ✔ for loop
         * ✔ while loop
         *
         * do-while is used only when one mandatory execution
         * is required before validation.
         *
         * ---------------------------------------------------------------
         * 9. Best Practices
         * ---------------------------------------------------------------
         *
         * ✔ Use do-while only when the loop must execute at least once.
         *
         * ✔ Always update the loop variable.
         *
         * ✔ Keep the condition simple and readable.
         *
         * ✔ Avoid unnecessary do-while loops when a for or while loop
         * better expresses the logic.
         *
         * ===============================================================
         */
    }
}