package javapractice.ex_10_For_Loop;

public class Lab103_For_If_LOOP {

    public static void main(String[] args) {

        //======================================================================
        System.out.println("===== IF ELSE EXAMPLE =====");
        //======================================================================
        for (int tejas = 0; tejas < 18; tejas++) {
            if (tejas > 15) {
                System.out.println("Gift from Papa, Iphone 99");
            } else {
                System.out.println("No Gift, you are a KID");
            }
        }

        //======================================================================
        System.out.println("\n===== EMPTY FOR LOOP =====");
        //======================================================================
        for (int emptyLoop = 0; emptyLoop < 10; emptyLoop++) {
            // Empty Body
        }

        //======================================================================
        System.out.println("\n===== VARIABLE DECLARED OUTSIDE LOOP =====");
        //======================================================================
        int outsideCounter = 10;
        for (; outsideCounter > 0; outsideCounter--) {
            System.out.println(outsideCounter);
        }

        //======================================================================
        System.out.println("\n===== LONG DATA TYPE =====");
        //======================================================================
        for (long longCounter = 1L; longCounter < 10; longCounter++) {
            System.out.println(longCounter);
        }

        //======================================================================
        System.out.println("\n===== FLOAT DATA TYPE =====");
        //======================================================================
        for (float floatCounter = 0.0f; floatCounter < 10.67; floatCounter++) {
            System.out.println("Hi, Float -> " + floatCounter);
        }

        //======================================================================
        System.out.println("\n===== 0 TO 10 (<=) =====");
        //======================================================================
        for (int counter1 = 0; counter1 <= 10; counter1++) {
            System.out.println(counter1);
        }

        //======================================================================
        System.out.println("\n===== 1 TO 10 (<=) =====");
        //======================================================================
        for (int counter2 = 1; counter2 <= 10; counter2++) {
            System.out.println(counter2);
        }

        //======================================================================
        System.out.println("\n===== 0 TO 9 (<) =====");
        //======================================================================
        for (int counter3 = 0; counter3 < 10; counter3++) {
            System.out.println(counter3);
        }

        //======================================================================
        System.out.println("\n===== PRE-INCREMENT =====");
        //======================================================================
        for (int counter4 = 0; counter4 < 10; ++counter4) {
            System.out.println(counter4);
        }

        //======================================================================
        System.out.println("\n===== ODD NUMBERS FROM 1 TO 50 =====");
        //======================================================================
        for (int oddCounter = 1; oddCounter <= 50; oddCounter++) {
            if (oddCounter % 2 != 0) {
                System.out.println("Odd => " + oddCounter);
            }
        }

        //======================================================================
        System.out.println("\n===== BREAK EXAMPLE =====");
        //======================================================================
        for (int breakCounter = 0; breakCounter < 50; breakCounter++) {
            if (breakCounter == 5) {
                break;
            }
            System.out.println(breakCounter);
        }

        System.out.println("End");

        //======================================================================
        System.out.println("\n===== CONTINUE EXAMPLE =====");
        //======================================================================
        int num = 10;
        for (int continueCounter = 0; continueCounter < num; continueCounter++) {
            if (continueCounter == 5) {
                continue;
            }
            System.out.println(continueCounter);
        }

        //======================================================================
        System.out.println("\n===== EVEN NUMBERS FROM 0 TO 50 =====");
        //======================================================================
        for (int evenCounter = 0; evenCounter <= 50; evenCounter++) {
            if (evenCounter % 2 != 0) {
                continue;
            }
            System.out.println(evenCounter);
        }
    }

    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ======================= Senior SDET Concepts ==========================
     *
     * 1. for Loop
     * ----------------------------------------------------------------------
     * Syntax:
     *
     * for (Initialization; Condition; Updation) {
     *      // Code
     * }
     *
     * Execution Order:
     * Initialization -> Condition -> Body -> Updation -> Condition...
     *
     * Initialization executes only once.
     * Condition executes before every iteration.
     * Updation executes after every iteration.
     *
     * ----------------------------------------------------------------------
     * 2. Components of a for Loop
     * ----------------------------------------------------------------------
     * Initialization :
     *      Executes only once.
     *      Used to initialize loop variable.
     *
     * Condition :
     *      Returns true or false.
     *      If true -> loop continues.
     *      If false -> loop terminates.
     *
     * Updation :
     *      Increments/Decrements the loop variable.
     *
     * Example:
     *
     * for(int i=0; i<5; i++)
     *
     * Initialization -> i = 0
     * Condition      -> i < 5
     * Updation       -> i++
     *
     * ----------------------------------------------------------------------
     * 3. Empty for Loop
     * ----------------------------------------------------------------------
     * A for loop can have an empty body.
     *
     * Example:
     *
     * for(int i=0;i<10;i++){}
     *
     * Mostly used when only iteration is required without any processing.
     *
     * ----------------------------------------------------------------------
     * 4. Variable Declaration Outside Loop
     * ----------------------------------------------------------------------
     * Loop variable can also be declared outside the for loop.
     *
     * Example:
     *
     * int i = 10;
     * for(; i>0; i--)
     *
     * Advantage:
     * Variable can be accessed even after the loop completes.
     *
     * ----------------------------------------------------------------------
     * 5. Different Data Types
     * ----------------------------------------------------------------------
     * Java allows any numeric data type inside a for loop.
     *
     * Examples:
     *
     * int
     * long
     * float
     * double
     * char
     *
     * Interview Note:
     * boolean is NOT allowed as a loop variable.
     *
     * ----------------------------------------------------------------------
     * 6. Pre Increment vs Post Increment
     * ----------------------------------------------------------------------
     * i++
     * Returns current value and then increments.
     *
     * ++i
     * Increments first and then returns value.
     *
     * Inside a for loop:
     *
     * i++
     * ++i
     *
     * Both behave exactly the same because the returned value is ignored.
     *
     * ----------------------------------------------------------------------
     * 7. Even and Odd Number Logic
     * ----------------------------------------------------------------------
     * Even Number:
     *
     * number % 2 == 0
     *
     * Odd Number:
     *
     * number % 2 != 0
     *
     * Very common interview logic.
     *
     * ----------------------------------------------------------------------
     * 8. break Statement
     * ----------------------------------------------------------------------
     * break immediately terminates the loop.
     *
     * Control moves to the first statement after the loop.
     *
     * Used when the required result is already found.
     *
     * Example:
     *
     * Searching an element.
     * Login successful.
     * Stop reading file.
     *
     * ----------------------------------------------------------------------
     * 9. continue Statement
     * ----------------------------------------------------------------------
     * continue skips the current iteration.
     *
     * Remaining statements inside the loop are skipped.
     *
     * Next iteration starts immediately.
     *
     * Used for filtering unwanted data.
     *
     * Example:
     *
     * Skip failed records.
     * Skip odd numbers.
     * Skip invalid test data.
     *
     * ----------------------------------------------------------------------
     * 10. Infinite Loop
     * ----------------------------------------------------------------------
     * Example:
     *
     * for(;;)
     *
     * Runs forever until break is encountered.
     *
     * ----------------------------------------------------------------------
     * 11. Time Complexity
     * ----------------------------------------------------------------------
     * Normal for loop:
     *
     * O(n)
     *
     * Nested for loop:
     *
     * O(n²)
     *
     * Triple nested:
     *
     * O(n³)
     *
     * Frequently asked in interviews.
     *
     * ----------------------------------------------------------------------
     * 12. Common Mistakes
     * ----------------------------------------------------------------------
     * ❌ Wrong condition causing infinite loop.
     *
     * ❌ Missing increment/decrement.
     *
     * ❌ Modifying loop variable inside loop body unnecessarily.
     *
     * ❌ Off-by-One Errors
     *
     * Example:
     *
     * i <= 10
     *
     * executes 11 times.
     *
     * i < 10
     *
     * executes 10 times.
     *
     * ----------------------------------------------------------------------
     * 13. SDET Real-Time Usage
     * ----------------------------------------------------------------------
     * for loops are heavily used in Automation Frameworks.
     *
     * Examples:
     *
     * ✔ Reading Excel rows
     * ✔ Iterating WebElements
     * ✔ Validating Table Data
     * ✔ Reading JSON Arrays
     * ✔ API Response Validation
     * ✔ Database Result Verification
     * ✔ Capturing Screenshot for Multiple Browsers
     * ✔ Executing Data Driven Tests
     *
     * Example:
     *
     * for(WebElement element : elements){
     *      System.out.println(element.getText());
     * }
     *
     * ----------------------------------------------------------------------
     * 14. Interview Questions
     * ----------------------------------------------------------------------
     * Q1. Can we declare multiple variables in a for loop?
     * Answer:
     * Yes.
     *
     * for(int i=0, j=10; i<j; i++, j--)
     *
     * ---------------------------------------------------
     *
     * Q2. Can initialization be omitted?
     * Yes.
     *
     * ---------------------------------------------------
     *
     * Q3. Can updation be omitted?
     * Yes.
     *
     * ---------------------------------------------------
     *
     * Q4. Can condition be omitted?
     * Yes.
     *
     * for(;;)
     *
     * creates an infinite loop.
     *
     * ---------------------------------------------------
     *
     * Q5. Difference between break and continue?
     *
     * break
     * -----
     * Exits the loop completely.
     *
     * continue
     * --------
     * Skips only the current iteration.
     *
     * ----------------------------------------------------------------------
     * 15. Best Practices
     * ----------------------------------------------------------------------
     * ✔ Use meaningful loop variable names when possible.
     *
     * ✔ Keep loop conditions simple and readable.
     *
     * ✔ Avoid modifying loop variables inside the loop body.
     *
     * ✔ Use break only when early termination is required.
     *
     * ✔ Use continue only when skipping specific conditions improves readability.
     *
     * ✔ Prefer enhanced for-each loops when index access is not required.
     *
     * ======================================================================
     */


}