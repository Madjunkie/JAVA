package ex_13_Functions;

public class Lab132_UD_Part1 {

    public static void main(String[] args) {

        //======================================================================
        // User Defined Functions (Methods)
        // Concept:
        // User Defined Methods are methods created by the programmer
        // to perform a specific task.
        //
        // Advantages:
        // ✔ Code Reusability
        // ✔ Better Readability
        // ✔ Easy Maintenance
        // ✔ Modular Programming
        //======================================================================

        System.out.println("========== User Defined Methods ==========");

        // Java supports four types of User Defined Methods:
        //
        // 1. Without Parameters and Without Return Type
        // 2. Without Parameters but With Return Type
        // 3. With Parameters and Without Return Type
        // 4. With Parameters and With Return Type



        //======================================================================
        // 1. Without Parameters and Without Return Type
        // Concept:
        // This method accepts no input and returns no value.
        // It simply performs an action.
        //======================================================================

        System.out.println("\n========== 1. Without Parameters & Without Return Type ==========");

        wop_wor_greet();



        //======================================================================
        // 2. Without Parameters but With Return Type
        // Concept:
        // This method does not accept any input,
        // but returns a value to the caller.
        //======================================================================

        System.out.println("\n========== 2. Without Parameters & With Return Type ==========");

        String message = wop_wr_greet_2();

        System.out.println("Returned Message : " + message);



        //======================================================================
        // 3. With Parameters and Without Return Type
        // Concept:
        // This method accepts input values
        // but does not return anything.
        //
        // Parameters:
        // name, age, salary
        //======================================================================

        System.out.println("\n========== 3. With Parameters & Without Return Type ==========");

        greet_with_details("Madhu", 65, 100);



        //======================================================================
        // 4. With Parameters and With Return Type
        // Concept:
        // This method accepts input values,
        // performs an operation,
        // and returns the result.
        //======================================================================

        System.out.println("\n========== 4. With Parameters & With Return Type ==========");

        int sum = sum_of_two_numbers(3, 4);

        System.out.println("Sum of Two Numbers : " + sum);

    }



    //======================================================================
    // Method:
    // sum_of_two_numbers()
    //
    // Concept:
    // Accepts two integer parameters,
    // adds them,
    // and returns the result.
    //
    // Return Type:
    // int
    //======================================================================

    static int sum_of_two_numbers(int num1, int num2) {

        return num1 + num2;

    }



    //======================================================================
    // Method:
    // greet_with_details()
    //
    // Concept:
    // Accepts multiple parameters.
    //
    // Performs an action but returns nothing.
    //
    // Return Type:
    // void
    //======================================================================

    static void greet_with_details(String name, int age, int salary) {

        System.out.println("Employee Name   : " + name);

        System.out.println("Employee Age    : " + age);

        System.out.println("Employee Salary : " + salary);

    }



    //======================================================================
    // Method:
    // wop_wr_greet_2()
    //
    // Concept:
    // No parameters.
    //
    // Returns a String value.
    //
    // Return Type:
    // String
    //======================================================================

    static String wop_wr_greet_2() {

        return "Hello Madhu, Welcome to Java Functions";

    }



    //======================================================================
    // Method:
    // wop_wor_greet()
    //
    // Concept:
    // No Parameters.
    //
    // No Return Type.
    //
    // Performs only an action.
    //======================================================================

    static void wop_wor_greet() {

        System.out.println("Hello, Welcome to Java Functions");

    }



    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. User Defined Method
     * ---------------------------------------------------------------
     * A User Defined Method is a method created by the programmer
     * to perform a reusable task.
     *
     * Benefits:
     * ✔ Code Reusability
     * ✔ Better Readability
     * ✔ Easy Debugging
     * ✔ Easy Maintenance
     * ✔ Modular Framework Design
     *
     * ---------------------------------------------------------------
     * 2. Four Types of Methods
     * ---------------------------------------------------------------
     *
     * Type 1:
     * Without Parameters
     * Without Return Type
     *
     * Example:
     *
     * greet();
     *
     * Used for:
     * Printing logs
     * Launch Browser
     * Close Browser
     *
     * ---------------------------------------------------------------
     *
     * Type 2:
     * Without Parameters
     * With Return Type
     *
     * Example:
     *
     * String browser = getBrowser();
     *
     * Used for:
     * Reading Config Values
     * Reading Environment Name
     * Getting Current URL
     *
     * ---------------------------------------------------------------
     *
     * Type 3:
     * With Parameters
     * Without Return Type
     *
     * Example:
     *
     * login(username,password);
     *
     * Used for:
     * Entering Login Details
     * Filling Registration Form
     * Clicking Dynamic Elements
     *
     * ---------------------------------------------------------------
     *
     * Type 4:
     * With Parameters
     * With Return Type
     *
     * Example:
     *
     * int total = add(10,20);
     *
     * Used for:
     * Calculations
     * API Response Validation
     * Database Result Verification
     * Business Logic
     *
     * ---------------------------------------------------------------
     * 3. Parameters vs Arguments
     * ---------------------------------------------------------------
     *
     * Parameters
     * ----------
     * Variables declared in the method definition.
     *
     * Example:
     *
     * add(int a,int b)
     *
     * a and b are Parameters.
     *
     * Arguments
     * ---------
     * Actual values passed during method call.
     *
     * add(10,20);
     *
     * 10 and 20 are Arguments.
     *
     * ---------------------------------------------------------------
     * 4. Method Call Flow
     * ---------------------------------------------------------------
     *
     * main()
     *      ↓
     * Calls Method
     *      ↓
     * Method Executes
     *      ↓
     * Returns Value (if applicable)
     *      ↓
     * Control returns to main()
     *
     * ---------------------------------------------------------------
     * 5. Stack Memory Concept
     * ---------------------------------------------------------------
     *
     * Every method invocation creates a new Stack Frame.
     *
     * Once the method execution completes,
     * the Stack Frame is removed automatically.
     *
     * ---------------------------------------------------------------
     * 6. Real-Time SDET Usage
     * ---------------------------------------------------------------
     *
     * Every Automation Framework is built using reusable methods.
     *
     * Common Framework Methods:
     *
     * ✔ launchBrowser()
     * ✔ login()
     * ✔ logout()
     * ✔ searchProduct()
     * ✔ clickElement()
     * ✔ enterText()
     * ✔ captureScreenshot()
     * ✔ readExcelData()
     * ✔ readConfig()
     * ✔ getResponseCode()
     * ✔ validateDatabase()
     *
     * Page Object Model (POM) heavily relies on methods,
     * where each page action is implemented as a reusable method.
     *
     * ---------------------------------------------------------------
     * 7. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. What are the four types of User Defined Methods?
     *
     * 1. Without Parameters & Without Return Type
     * 2. Without Parameters & With Return Type
     * 3. With Parameters & Without Return Type
     * 4. With Parameters & With Return Type
     *
     * ---------------------------------------------------------------
     *
     * Q2. Difference between Parameters and Arguments?
     *
     * Parameters -> Declared in Method Definition.
     *
     * Arguments -> Values Passed During Method Call.
     *
     * ---------------------------------------------------------------
     *
     * Q3. Why are methods important in Selenium Framework?
     *
     * They improve:
     *
     * ✔ Reusability
     * ✔ Maintainability
     * ✔ Readability
     * ✔ Framework Scalability
     *
     * ---------------------------------------------------------------
     *
     * Q4. Which type of method is most commonly used in Automation?
     *
     * With Parameters and Without Return Type
     *
     * Example:
     *
     * login(username,password)
     *
     * Because automation actions usually receive input
     * but do not need to return a value.
     *
     * ---------------------------------------------------------------
     * 8. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use meaningful method names.
     *
     * ✔ Keep one responsibility per method.
     *
     * ✔ Use parameters instead of hardcoding values.
     *
     * ✔ Return values instead of printing them whenever possible.
     *
     * ✔ Create reusable utility methods for common operations.
     *
     * ✔ Follow DRY (Don't Repeat Yourself) principle.
     *
     * ===============================================================
     */

}