package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab05_ConstructorChaining
 * ============================================================================
 * Concept:
 * Constructor Chaining means calling one constructor from another constructor
 * within the same class using the this() keyword.
 *
 * Benefits:
 * 1. Avoids duplicate code.
 * 2. Improves code reusability.
 * 3. Makes constructor initialization easier to maintain.
 * 4. Follows the DRY (Don't Repeat Yourself) principle.
 *
 * Rule:
 * this() must always be the FIRST statement inside a constructor.
 * ============================================================================
 */

public class Lab05_ConstructorChaining {

    //==========================================================================
    // Instance Variables
    // These variables belong to every object.
    //==========================================================================

    int id;
    String name;
    double salary;
    String department;


    //==========================================================================
    // Constructor 1
    // No Argument Constructor
    //
    // Action:
    // Calls Constructor 2 using this().
    //
    // Concept:
    // Constructor chaining begins here.
    //==========================================================================

    public Lab05_ConstructorChaining() {

        this(0, "Unknown");
    }


    //==========================================================================
    // Constructor 2
    // Parameterized Constructor (id, name)
    //
    // Action:
    // Calls Constructor 3.
    //
    // Concept:
    // Instead of assigning values here,
    // responsibility is delegated to another constructor.
    //==========================================================================

    public Lab05_ConstructorChaining(int id, String name) {

        this(id, name, 0.0);
    }


    //==========================================================================
    // Constructor 3
    // Parameterized Constructor (id, name, salary)
    //
    // Action:
    // Calls Constructor 4.
    //
    // Concept:
    // Gradually builds object initialization.
    //==========================================================================

    public Lab05_ConstructorChaining(int id, String name, double salary) {

        this(id, name, salary, "Not Assigned");
    }


    //==========================================================================
    // Constructor 4
    // Full Constructor
    //
    // Action:
    // Initializes all instance variables.
    //
    // Concept:
    // Final constructor where actual object initialization happens.
    //==========================================================================

    public Lab05_ConstructorChaining(int id,
                                     String name,
                                     double salary,
                                     String department) {

        System.out.println("Constructor 4 (Full Constructor) Called");

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Displays all object information.
    //
    // Concept:
    // Reads instance variables initialized through constructor chaining.
    //==========================================================================

    public void displayInfo() {

        System.out.println("--------------------------------------");

        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Salary     : " + salary);
        System.out.println("Department : " + department);

        System.out.println("--------------------------------------");
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates Constructor Chaining.
    // Every constructor eventually reaches Constructor 4.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Object 1
        // Calls Constructor 1
        // Constructor1 -> Constructor2 -> Constructor3 -> Constructor4
        //======================================================================

        System.out.println("========== Employee 1 ==========");

        Lab05_ConstructorChaining emp1 =
                new Lab05_ConstructorChaining();

        emp1.displayInfo();


        //======================================================================
        // Object 2
        // Calls Constructor 2
        // Constructor2 -> Constructor3 -> Constructor4
        //======================================================================

        System.out.println("\n========== Employee 2 ==========");

        Lab05_ConstructorChaining emp2 =
                new Lab05_ConstructorChaining(101, "John");

        emp2.displayInfo();


        //======================================================================
        // Object 3
        // Calls Constructor 3
        // Constructor3 -> Constructor4
        //======================================================================

        System.out.println("\n========== Employee 3 ==========");

        Lab05_ConstructorChaining emp3 =
                new Lab05_ConstructorChaining(102, "Jane", 60000);

        emp3.displayInfo();


        //======================================================================
        // Object 4
        // Calls Constructor 4 Directly
        //======================================================================

        System.out.println("\n========== Employee 4 ==========");

        Lab05_ConstructorChaining emp4 =
                new Lab05_ConstructorChaining(103,
                        "Bob",
                        55000,
                        "IT");

        emp4.displayInfo();
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is Constructor Chaining?
     * ------------------------------------------------------------------------
     * Constructor Chaining is the process of calling one constructor
     * from another constructor using this().
     *
     * It helps avoid duplicate initialization code.
     *
     * Example:
     *
     * Constructor A
     *      ↓
     * Constructor B
     *      ↓
     * Constructor C
     *      ↓
     * Constructor D
     *
     * Only the last constructor performs the actual initialization.
     *
     * ------------------------------------------------------------------------
     * 2. Why Constructor Chaining?
     * ------------------------------------------------------------------------
     *
     * Without constructor chaining:
     *
     * Every constructor contains repeated initialization code.
     *
     * Constructor chaining centralizes initialization
     * into one constructor.
     *
     * Benefits:
     *
     * ✔ Cleaner Code
     * ✔ Less Duplication
     * ✔ Easy Maintenance
     * ✔ Better Readability
     *
     * ------------------------------------------------------------------------
     * 3. Rules of this()
     * ------------------------------------------------------------------------
     *
     * ✔ this() calls another constructor of the same class.
     *
     * ✔ It must always be the FIRST statement
     * inside a constructor.
     *
     * ✔ Constructor chaining cannot form a loop.
     *
     * Example:
     *
     * A() -> B()
     * B() -> A()
     *
     * This causes:
     *
     * Recursive Constructor Invocation
     *
     * Compile-Time Error.
     *
     * ------------------------------------------------------------------------
     * 4. Constructor Chaining Flow
     * ------------------------------------------------------------------------
     *
     * In this example:
     *
     * new Employee()
     *
     * ↓
     *
     * Constructor()
     *
     * ↓
     *
     * Constructor(id,name)
     *
     * ↓
     *
     * Constructor(id,name,salary)
     *
     * ↓
     *
     * Constructor(id,name,salary,department)
     *
     * Actual initialization happens only once.
     *
     * ------------------------------------------------------------------------
     * 5. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * Constructor Chaining is commonly used in Selenium Automation
     * Frameworks to centralize object initialization and reduce
     * duplicate code.
     *
     * ------------------------------------------------
     * Example 1: BasePage Initialization
     * ------------------------------------------------
     *
     * public class BasePage {
     *
     *     protected WebDriver driver;
     *     protected WebDriverWait wait;
     *
     *     public BasePage(WebDriver driver){
     *         this(driver,
     *              new WebDriverWait(driver,
     *              Duration.ofSeconds(10)));
     *     }
     *
     *     public BasePage(WebDriver driver,
     *                     WebDriverWait wait){
     *         this.driver = driver;
     *         this.wait = wait;
     *     }
     * }
     *
     * Here:
     *
     * Constructor 1
     *      ↓
     * Constructor 2
     *
     * Initialization happens only once.
     *
     * ------------------------------------------------
     * Example 2: DriverFactory
     * ------------------------------------------------
     *
     * public class DriverFactory{
     *
     *     public DriverFactory(){
     *         this("chrome");
     *     }
     *
     *     public DriverFactory(String browser){
     *         this(browser, false);
     *     }
     *
     *     public DriverFactory(String browser,
     *                          boolean headless){
     *
     *         // Driver initialization
     *     }
     * }
     *
     * TestNG Usage:
     *
     * DriverFactory factory =
     *      new DriverFactory();
     *
     * DriverFactory factory =
     *      new DriverFactory("edge");
     *
     * DriverFactory factory =
     *      new DriverFactory("chrome", true);
     *
     * ------------------------------------------------
     * Example 3: LoginPage
     * ------------------------------------------------
     *
     * public class LoginPage{
     *
     *     public LoginPage(WebDriver driver){
     *         this(driver,
     *              new WebDriverWait(driver,
     *              Duration.ofSeconds(10)));
     *     }
     *
     *     public LoginPage(WebDriver driver,
     *                      WebDriverWait wait){
     *         this.driver = driver;
     *         this.wait = wait;
     *     }
     * }
     *
     * ------------------------------------------------
     * Example 4: API Client
     * ------------------------------------------------
     *
     * public class ApiClient{
     *
     *     public ApiClient(){
     *         this("https://api.demo.com");
     *     }
     *
     *     public ApiClient(String baseUrl){
     *         this(baseUrl, null);
     *     }
     *
     *     public ApiClient(String baseUrl,
     *                      String token){
     *         // Initialization
     *     }
     * }
     *
     * ------------------------------------------------
     * Example 5: Database Utility
     * ------------------------------------------------
     *
     * public class DatabaseUtil{
     *
     *     public DatabaseUtil(){
     *         this("localhost");
     *     }
     *
     *     public DatabaseUtil(String url){
     *         this(url, "admin", "password");
     *     }
     *
     *     public DatabaseUtil(String url,
     *                         String username,
     *                         String password){
     *         // Database Connection
     *     }
     * }
     *
     * ------------------------------------------------
     * Benefits in Automation Frameworks
     * ------------------------------------------------
     *
     * ✔ Eliminates duplicate initialization code.
     *
     * ✔ Centralizes object creation logic.
     *
     * ✔ Makes Page Objects easier to maintain.
     *
     * ✔ Supports multiple initialization scenarios.
     *
     * ✔ Improves framework scalability.
     *
     * ✔ Follows the DRY (Don't Repeat Yourself) principle.
     *
     * ✔ Makes constructor maintenance easier when new
     * configuration parameters are introduced.
     *
     * ------------------------------------------------------------------------
     * 6. Constructor Chaining vs super()
     * ------------------------------------------------------------------------
     *
     * this()
     * -------
     * Calls another constructor
     * in the SAME class.
     *
     * super()
     * --------
     * Calls constructor
     * of the PARENT class.
     *
     * Only one of them
     * can appear as the first statement.
     *
     * ------------------------------------------------------------------------
     * 7. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What is Constructor Chaining?
     *
     * Answer:
     * Calling one constructor from another constructor
     * using this().
     *
     * ------------------------------------------------
     *
     * Q2. Why use Constructor Chaining?
     *
     * Answer:
     *
     * ✔ Avoid duplicate code
     * ✔ Improve maintainability
     * ✔ Centralize initialization
     *
     * ------------------------------------------------
     *
     * Q3. Can this() and super() be used together?
     *
     * Answer:
     * No.
     *
     * Both must be the first statement.
     *
     * Therefore only one can be used.
     *
     * ------------------------------------------------
     *
     * Q4. What happens if this() is not first?
     *
     * Answer:
     *
     * Compile-Time Error.
     *
     * ------------------------------------------------------------------------
     * 8. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Keep actual initialization in one constructor.
     *
     * ✔ Use constructor chaining to reduce duplicate code.
     *
     * ✔ Keep constructors simple.
     *
     * ✔ Do not perform complex business logic inside constructors.
     *
     * ✔ Use meaningful default values.
     *
     * ------------------------------------------------------------------------
     * 9. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Constructor chaining itself:
     *
     * O(1)
     *
     * Each constructor simply delegates to another constructor
     * and initializes a fixed number of variables.
     *
     * ========================================================================
     */
}