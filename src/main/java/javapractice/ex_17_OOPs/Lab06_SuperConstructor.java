package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab06_SuperConstructor
 * ============================================================================
 * Concept:
 * The 'super' keyword is used to refer to the immediate parent class.
 *
 * It is mainly used to:
 *
 * 1. Call the parent class constructor.
 * 2. Access parent class variables.
 * 3. Access parent class methods.
 *
 * Rule:
 * super() must always be the FIRST statement inside a child constructor.
 *
 * If we don't explicitly call super(), Java automatically inserts
 * super() (default constructor) if available.
 * ============================================================================
 */

public class Lab06_SuperConstructor {

    //==========================================================================
    // Parent Class
    // Concept:
    // Employee is the Base (Parent) class.
    // Common properties are defined here.
    //==========================================================================

    static class Employee {

        int id;
        String name;


        //======================================================================
        // Parent Constructor
        //
        // Action:
        // Initializes parent class variables.
        //
        // Concept:
        // This constructor is invoked using super()
        // from the child class.
        //======================================================================

        public Employee(int id, String name) {

            System.out.println("Parent Constructor Called");

            this.id = id;
            this.name = name;
        }


        //======================================================================
        // display()
        //
        // Action:
        // Displays common employee details.
        //
        // Concept:
        // Child classes inherit this method.
        //======================================================================

        public void display() {

            System.out.println("--------------------------------");

            System.out.println("ID   : " + id);
            System.out.println("Name : " + name);

            System.out.println("--------------------------------");
        }
    }


    //==========================================================================
    // Child Class
    //
    // Concept:
    // Manager inherits all properties and methods
    // from Employee using extends.
    //==========================================================================

    static class Manager extends Employee {

        double salary;
        String department;


        //======================================================================
        // Child Constructor
        //
        // Action:
        // Calls Parent Constructor using super().
        //
        // Concept:
        // Parent constructor always executes before
        // child constructor.
        //======================================================================

        public Manager(int id,
                       String name,
                       double salary,
                       String department) {

            super(id, name);

            System.out.println("Child Constructor Called");

            this.salary = salary;
            this.department = department;
        }


        //======================================================================
        // displayManagerInfo()
        //
        // Action:
        // Displays both parent and child class information.
        //
        // Concept:
        // Calls inherited method display()
        // and then prints child-specific variables.
        //======================================================================

        public void displayManagerInfo() {

            display();

            System.out.println("Salary     : " + salary);
            System.out.println("Department : " + department);

            System.out.println("--------------------------------");
        }
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates the use of super() constructor.
    //
    // Execution Flow:
    //
    // Parent Constructor
    // ↓
    // Child Constructor
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Creating Manager Object 1
        //======================================================================

        System.out.println("========== Manager 1 ==========");

        Manager mgr =
                new Manager(101,
                        "John",
                        75000,
                        "IT");

        mgr.displayManagerInfo();


        //======================================================================
        // Creating Manager Object 2
        //======================================================================

        System.out.println("\n========== Manager 2 ==========");

        Manager mgr2 =
                new Manager(102,
                        "Jane",
                        80000,
                        "HR");

        mgr2.displayManagerInfo();
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is super()?
     * ------------------------------------------------------------------------
     * super() is a special keyword used to invoke the constructor
     * of the immediate parent class.
     *
     * It establishes the inheritance chain by ensuring that
     * parent class initialization happens before child initialization.
     *
     * ------------------------------------------------------------------------
     * 2. Why use super()?
     * ------------------------------------------------------------------------
     *
     * Parent class contains common properties.
     *
     * Example:
     *
     * Employee
     * --------
     * id
     * name
     *
     * Manager
     * -------
     * salary
     * department
     *
     * Instead of initializing id and name again,
     * child class delegates that work to the parent constructor.
     *
     * This promotes:
     *
     * ✔ Code Reuse
     * ✔ Better Maintainability
     * ✔ Cleaner Design
     *
     * ------------------------------------------------------------------------
     * 3. Constructor Execution Flow
     * ------------------------------------------------------------------------
     *
     * Creating:
     *
     * new Manager(...)
     *
     * Execution Order:
     *
     * Manager()
     *        ↓
     * super(...)
     *        ↓
     * Employee()
     *        ↓
     * Employee initialized
     *        ↓
     * Manager initialized
     *
     * Parent constructor always executes first.
     *
     * ------------------------------------------------------------------------
     * 4. Common Uses of super
     * ------------------------------------------------------------------------
     *
     * ✔ Call Parent Constructor
     *
     * super(id, name);
     *
     * ------------------------------------------------
     *
     * ✔ Access Parent Variable
     *
     * super.name;
     *
     * ------------------------------------------------
     *
     * ✔ Call Parent Method
     *
     * super.display();
     *
     * Useful when child overrides a method but still
     * needs parent implementation.
     *

     * ------------------------------------------------------------------------
     * 5. Real-Time Automation Usage (Selenium + Java + TestNG)
     * ------------------------------------------------------------------------
     *
     * In Selenium Automation Frameworks, super() is commonly used so that
     * child classes can reuse common initialization logic from parent classes.
     *
     * Example 1: BaseTest and LoginTest
     * ---------------------------------
     *
     * public class BaseTest {
     *
     *     protected WebDriver driver;
     *
     *     public BaseTest() {
     *         driver = DriverFactory.initDriver("chrome");
     *         System.out.println("Driver Initialized");
     *     }
     * }
     *
     * public class LoginTest extends BaseTest {
     *
     *     public LoginTest() {
     *         super(); // Calls BaseTest constructor
     *     }
     *
     *     @Test
     *     public void loginTest() {
     *         driver.get("https://example.com");
     *     }
     * }
     *
     * Here, super() ensures WebDriver is initialized before any test executes.
     *
     * ------------------------------------------------------------------------
     * Example 2: BasePage and LoginPage
     * ------------------------------------------------------------------------
     *
     * public class BasePage {
     *
     *     protected WebDriver driver;
     *
     *     public BasePage(WebDriver driver) {
     *         this.driver = driver;
     *     }
     * }
     *
     * public class LoginPage extends BasePage {
     *
     *     public LoginPage(WebDriver driver) {
     *         super(driver);
     *     }
     *
     *     public void login(String user, String pass) {
     *         // Login functionality
     *     }
     * }
     *
     * Every page object automatically receives the same WebDriver instance.
     *
     * ------------------------------------------------------------------------
     * Example 3: Base API Class (Rest Assured)
     * ------------------------------------------------------------------------
     *
     * public class BaseAPI {
     *
     *     protected RequestSpecification request;
     *
     *     public BaseAPI() {
     *         request = RestAssured.given();
     *     }
     * }
     *
     * public class UserAPI extends BaseAPI {
     *
     *     public UserAPI() {
     *         super();
     *     }
     * }
     *
     * Common API configuration is initialized once in the parent class.
     *
     * ------------------------------------------------------------------------
     * Example 4: Driver Factory
     * ------------------------------------------------------------------------
     *
     * public class DriverFactory {
     *
     *     protected WebDriver driver;
     *
     *     public DriverFactory() {
     *         driver = new ChromeDriver();
     *     }
     * }
     *
     * public class CustomDriverFactory extends DriverFactory {
     *
     *     public CustomDriverFactory() {
     *         super();
     *     }
     * }
     *
     * Parent constructor handles browser initialization while child classes
     * can extend additional browser-specific functionality.
     *
     * ------------------------------------------------------------------------
     * Example 5: Report Initialization
     * ------------------------------------------------------------------------
     *
     * public class BaseTest {
     *
     *     protected ExtentReports report;
     *
     *     public BaseTest() {
     *         report = new ExtentReports();
     *     }
     * }
     *
     * public class LoginTest extends BaseTest {
     *
     *     public LoginTest() {
     *         super();
     *     }
     * }
     *
     * Reporting setup is inherited automatically by every test class.
     * ------------------------------------------------------------------------
     * 6. super() vs this()
     * ------------------------------------------------------------------------
     *
     * super()
     * --------
     * Calls Parent Constructor.
     *
     * Used for inheritance.
     *
     * ------------------------------------------------
     *
     * this()
     * --------
     * Calls another constructor
     * in the same class.
     *
     * Used for constructor chaining.
     *
     * ------------------------------------------------
     *
     * Only ONE of these can appear as the first statement.
     *
     * ------------------------------------------------------------------------
     * 7. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What is super()?
     *
     * Answer:
     * It calls the immediate parent class constructor.
     *
     * ------------------------------------------------
     *
     * Q2. Why should super() be the first statement?
     *
     * Answer:
     * Parent object must be initialized before child object.
     *
     * ------------------------------------------------
     *
     * Q3. What happens if we don't write super()?
     *
     * Answer:
     * Java automatically inserts:
     *
     * super();
     *
     * if the parent class has a default constructor.
     *
     * Otherwise,
     * compilation fails.
     *
     * ------------------------------------------------
     *
     * Q4. Can this() and super() be used together?
     *
     * Answer:
     * No.
     *
     * Both must be the first statement
     * in the constructor.
     *
     * ------------------------------------------------------------------------
     * 8. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Keep common initialization logic in the parent class.
     *
     * ✔ Use super() to avoid duplicate code.
     *
     * ✔ Call parent methods using super.method()
     * when method overriding is involved.
     *
     * ✔ Follow proper inheritance hierarchy.
     *
     * ✔ Keep parent classes generic and reusable.
     *
     * ------------------------------------------------------------------------
     * 9. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Constructor invocation using super():
     *
     * O(1)
     *
     * Parent constructor initializes a fixed number of variables,
     * making the operation constant time.
     *
     * ========================================================================
     */
}