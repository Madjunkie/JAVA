package javapractice.ex_13_Functions;

public class Lab130_Simple_Method {

    public static void main(String[] args) {

        //======================================================================
        // Calling void Method
        // Concept:
        // A void method performs an action but does not return any value.
        // It is invoked directly using the method name.
        //======================================================================

        System.out.println("========== Calling non_return_function() ==========");

        non_return_function();


        //======================================================================
        // Calling int Return Method
        // Concept:
        // A method with an int return type returns an integer value.
        // The returned value can be stored in a variable or printed.
        //======================================================================

        System.out.println("\n========== Calling return_int() ==========");

        int number = return_int();

        System.out.println("Returned Integer Value : " + number);


        //======================================================================
        // Calling boolean Return Method
        // Concept:
        // A boolean method returns either true or false.
        // Mostly used in conditions, validations and decision making.
        //======================================================================

        System.out.println("\n========== Calling return_boolean() ==========");

        boolean status = return_boolean();

        System.out.println("Returned Boolean Value : " + status);


        //======================================================================
        // Calling float Return Method
        // Concept:
        // A float method returns a floating-point number.
        // Useful for decimal values like price, percentage, PI etc.
        //======================================================================

        System.out.println("\n========== Calling return_float_pi_value() ==========");

        float pi = return_float_pi_value();

        System.out.println("Returned Float Value : " + pi);

    }


    //======================================================================
    // non_return_function()
    // Concept:
    // A method with void return type.
    //
    // Performs an action but does not return any value.
    //
    // Return Type:
    // void
    //======================================================================

    static void non_return_function() {

        System.out.println("Print something - No Return Type");

    }


    //======================================================================
    // return_int()
    // Concept:
    // Returns an integer value to the calling method.
    //
    // Return Type:
    // int
    //======================================================================

    static int return_int() {

        System.out.println("Returning Integer Value");

        return 10;

    }


    //======================================================================
    // return_boolean()
    // Concept:
    // Returns a boolean value.
    //
    // Commonly used for:
    // Login Validation
    // API Validation
    // File Exists Check
    // Database Verification
    //
    // Return Type:
    // boolean
    //======================================================================

    static boolean return_boolean() {

        System.out.println("Returning Boolean Value");

        return true;

    }


    //======================================================================
    // return_float_pi_value()
    // Concept:
    // Returns a float value.
    //
    // Float values are represented using 'f'.
    //
    // Return Type:
    // float
    //======================================================================

    static float return_float_pi_value() {

        return 3.14f;

    }


    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. What is a Method?
     * ---------------------------------------------------------------
     * A method is a reusable block of code that performs a specific task.
     *
     * Advantages:
     * ✔ Code Reusability
     * ✔ Better Readability
     * ✔ Easy Maintenance
     * ✔ Modular Programming
     *
     * ---------------------------------------------------------------
     * 2. Method Syntax
     * ---------------------------------------------------------------
     *
     * accessModifier returnType methodName(parameters){
     *
     *      // Method Body
     *
     *      return value;
     * }
     *
     * Example:
     *
     * static int add(){
     *      return 10;
     * }
     *
     * ---------------------------------------------------------------
     * 3. Method Components
     * ---------------------------------------------------------------
     *
     * static
     * -------
     * Belongs to the class.
     * Can be called without creating an object.
     *
     * returnType
     * ----------
     * Specifies what value the method returns.
     *
     * methodName
     * ----------
     * Name used to call the method.
     *
     * parameters
     * ----------
     * Input values accepted by the method.
     *
     * ---------------------------------------------------------------
     * 4. void Method
     * ---------------------------------------------------------------
     *
     * Returns nothing.
     *
     * Used when only an action is required.
     *
     * Example:
     *
     * Printing logs
     * Clicking buttons
     * Taking screenshots
     *
     * ---------------------------------------------------------------
     * 5. Returning Methods
     * ---------------------------------------------------------------
     *
     * int
     * Returns Integer Value.
     *
     * boolean
     * Returns true/false.
     *
     * float
     * Returns decimal values.
     *
     * Methods can return only one value directly.
     *
     * ---------------------------------------------------------------
     * 6. Method Call Flow
     * ---------------------------------------------------------------
     *
     * main()
     *      ↓
     * Calls Method
     *      ↓
     * Method Executes
     *      ↓
     * Returns Value
     *      ↓
     * Control returns to main()
     *
     * ---------------------------------------------------------------
     * 7. Stack Memory Concept
     * ---------------------------------------------------------------
     *
     * Every method call creates a new Stack Frame.
     *
     * Example:
     *
     * main()
     *      ↓
     * return_int()
     *      ↓
     * returns 10
     *      ↓
     * Stack Frame Removed
     *
     * ---------------------------------------------------------------
     * 8. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * Methods are the backbone of Automation Frameworks.
     *
     * Examples:
     *
     * ✔ login()
     * ✔ launchBrowser()
     * ✔ closeBrowser()
     * ✔ clickElement()
     * ✔ enterText()
     * ✔ getResponseCode()
     * ✔ captureScreenshot()
     * ✔ readExcelData()
     * ✔ connectDatabase()
     *
     * Every reusable automation step should be implemented as a method.
     *
     * ---------------------------------------------------------------
     * 9. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Difference between void and returning methods?
     *
     * void
     * ----
     * Performs action.
     * Returns nothing.
     *
     * Returning Method
     * ----------------
     * Performs action and returns a value.
     *
     * ---------------------------------------------------------------
     *
     * Q2. Can a method return multiple values?
     *
     * Directly → No.
     *
     * Indirectly using:
     * ✔ Object
     * ✔ Array
     * ✔ Collection
     * ✔ Custom Class
     *
     * ---------------------------------------------------------------
     *
     * Q3. Why are methods important in automation?
     *
     * To eliminate duplicate code and improve framework
     * maintainability and reusability.
     *
     * ---------------------------------------------------------------
     * 10. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use meaningful method names.
     *
     * ✔ Keep methods focused on a single responsibility.
     *
     * ✔ Return values instead of printing them whenever possible.
     *
     * ✔ Avoid writing very large methods.
     *
     * ✔ Reuse methods instead of duplicating code.
     *
     * ===============================================================
     */
}