package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab07_CopyConstructor
 * ============================================================================
 * Concept:
 * A Copy Constructor is a constructor that creates a new object by copying
 * the values from an existing object of the same class.
 *
 * Java does not provide a built-in copy constructor like C++,
 * but we can implement one manually.
 *
 * Copy Constructor helps create duplicate objects without assigning
 * each field individually.
 * ============================================================================
 */

public class Lab07_CopyConstructor {

    //==========================================================================
    // Instance Variables
    // These variables belong to every object.
    //==========================================================================

    int id;
    String name;
    double salary;


    //==========================================================================
    // Original Constructor
    //
    // Action:
    // Initializes object with provided values.
    //==========================================================================

    public Lab07_CopyConstructor(int id,
                                 String name,
                                 double salary) {

        System.out.println("Original Constructor Called");

        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    //==========================================================================
    // Copy Constructor
    //
    // Action:
    // Creates a new object by copying values from another object.
    //
    // Concept:
    // Accepts an object of the same class as parameter.
    //==========================================================================

    public Lab07_CopyConstructor(Lab07_CopyConstructor employee) {

        System.out.println("Copy Constructor Called");

        this.id = employee.id;
        this.name = employee.name;
        this.salary = employee.salary;
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Displays current object information.
    //==========================================================================

    public void displayInfo() {

        System.out.println("--------------------------------");

        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Salary : " + salary);

        System.out.println("--------------------------------");
    }


    //==========================================================================
    // updateSalary()
    //
    // Action:
    // Updates salary of current object.
    //==========================================================================

    public void updateSalary(double salary) {

        this.salary = salary;
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates Copy Constructor.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Creating Original Object
        //======================================================================

        System.out.println("========== Original Employee ==========");

        Lab07_CopyConstructor emp1 =
                new Lab07_CopyConstructor(101,
                        "John",
                        50000);

        emp1.displayInfo();


        //======================================================================
        // Creating Copy Object
        //======================================================================

        System.out.println("\n========== Copied Employee ==========");

        Lab07_CopyConstructor emp2 =
                new Lab07_CopyConstructor(emp1);

        emp2.displayInfo();


        //======================================================================
        // Updating Copied Object
        //======================================================================

        System.out.println("\n========== Updating Copied Employee ==========");

        emp2.updateSalary(60000);

        System.out.println("\nOriginal Employee");

        emp1.displayInfo();

        System.out.println("\nCopied Employee");

        emp2.displayInfo();
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is a Copy Constructor?
     * ------------------------------------------------------------------------
     * A Copy Constructor creates a new object by copying values
     * from an existing object of the same class.
     *
     * Example:
     *
     * Employee emp2 = new Employee(emp1);
     *
     * Instead of assigning every field individually.
     *
     * ------------------------------------------------------------------------
     * 2. Why use a Copy Constructor?
     * ------------------------------------------------------------------------
     *
     * Without Copy Constructor:
     *
     * Employee emp2 = new Employee(
     *      emp1.id,
     *      emp1.name,
     *      emp1.salary);
     *
     * Copy Constructor simplifies this process.
     *
     * Benefits:
     *
     * ✔ Cleaner Code
     * ✔ Easy Object Duplication
     * ✔ Better Maintainability
     * ✔ Reduced Code Duplication
     *
     * ------------------------------------------------------------------------
     * 3. Object Copy Flow
     * ------------------------------------------------------------------------
     *
     * Employee emp1 = new Employee(...);
     *
     * Employee emp2 = new Employee(emp1);
     *
     * Execution:
     *
     * emp1 values
     *      ↓
     * Copy Constructor
     *      ↓
     * emp2 receives copied values
     *
     * emp1 and emp2 are different objects.
     *
     * ------------------------------------------------------------------------
     * 4. Shallow Copy vs Deep Copy
     * ------------------------------------------------------------------------
     *
     * Shallow Copy
     * ------------
     * Copies object references.
     *
     * Mutable objects may still be shared.
     *
     * Deep Copy
     * ---------
     * Creates completely independent copies
     * of mutable objects.
     *
     * This example copies primitive fields and immutable String,
     * so it behaves safely.
     *
     * ------------------------------------------------------------------------
     * 5. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * Copy constructors are useful when creating independent copies of
     * test data, configuration objects, or request payloads in automation.
     *
     * Example:
     *
     * TestData original =
     *      new TestData("madhu@gmail.com", "Password123");
     *
     * TestData copy =
     *      new TestData(original);
     *
     * copy.setEmail("newuser@gmail.com");
     *
     * Original test data remains unchanged.
     *
     * ------------------------------------------------
     * Selenium Java TestNG Example:
     *
     * public class LoginData {
     *
     *     String username;
     *     String password;
     *
     *     public LoginData(String username, String password){
     *         this.username = username;
     *         this.password = password;
     *     }
     *
     *     public LoginData(LoginData data){
     *         this.username = data.username;
     *         this.password = data.password;
     *     }
     * }
     *
     * @Test
     * public void loginTest(){
     *
     *     LoginData original =
     *          new LoginData("admin","admin123");
     *
     *     LoginData copied =
     *          new LoginData(original);
     *
     *     copied.username = "newAdmin";
     *
     *     // Original object remains unchanged.
     * }
     *
     * Similar usage:
     *
     * ✔ Copying Request Payloads
     * ✔ Cloning Test Data Objects
     * ✔ Environment Configuration Objects
     * ✔ Page Object State Duplication
     * ✔ Parallel Test Execution
     *
     * ------------------------------------------------------------------------
     * 6. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. Does Java have a built-in Copy Constructor?
     *
     * Answer:
     * No.
     * We implement it manually.
     *
     * ------------------------------------------------
     *
     * Q2. Why use a Copy Constructor?
     *
     * Answer:
     * To create another object having the same values
     * without manually assigning each field.
     *
     * ------------------------------------------------
     *
     * Q3. Does Copy Constructor create the same object?
     *
     * Answer:
     * No.
     *
     * It creates a completely new object
     * with copied values.
     *
     * ------------------------------------------------
     *
     * Q4. What is the difference between assignment and Copy Constructor?
     *
     * Employee emp2 = emp1;
     *
     * Both variables point to SAME object.
     *
     * Employee emp2 = new Employee(emp1);
     *
     * Creates a NEW object.
     *
     * ------------------------------------------------------------------------
     * 7. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Use Copy Constructors when duplicating objects.
     *
     * ✔ Prefer Deep Copy when objects contain mutable fields.
     *
     * ✔ Keep copy constructors simple.
     *
     * ✔ Copy only required fields.
     *
     * ✔ Avoid sharing mutable references unintentionally.
     *
     * ------------------------------------------------------------------------
     * 8. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Copy Constructor:
     *
     * O(n)
     *
     * where n is the number of fields copied.
     *
     * For this example, only three fields are copied,
     * so execution is effectively constant time.
     *
     * ========================================================================
     */
}