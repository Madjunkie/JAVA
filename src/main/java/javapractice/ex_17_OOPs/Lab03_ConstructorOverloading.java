package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab03_ConstructorOverloading
 * ============================================================================
 * Concept:
 * Constructor Overloading means creating multiple constructors in the same
 * class with different parameter lists.
 *
 * Java decides which constructor to call based on:
 * 1. Number of parameters
 * 2. Type of parameters
 * 3. Order of parameters
 *
 * Constructor Overloading is an example of Compile-Time Polymorphism
 * (Static Polymorphism).
 * ============================================================================
 */

public class Lab03_ConstructorOverloading {

    //==========================================================================
    // Instance Variables
    // These variables belong to each object.
    //==========================================================================

    int id;
    String name;
    double salary;


    //==========================================================================
    // Constructor 1
    // No Argument Constructor
    //
    // Action:
    // Initializes object with default values.
    // Called whenever object is created without parameters.
    //==========================================================================

    public Lab03_ConstructorOverloading() {

        System.out.println("Constructor 1 (No parameters) Called");

        id = 0;
        name = "Unknown";
        salary = 0.0;
    }


    //==========================================================================
    // Constructor 2
    // Parameterized Constructor (2 Parameters)
    //
    // Action:
    // Initializes only ID and Name.
    // Salary receives default value.
    //==========================================================================

    public Lab03_ConstructorOverloading(int id, String name) {

        System.out.println("Constructor 2 (id, name) Called");

        this.id = id;
        this.name = name;
        this.salary = 0.0;
    }


    //==========================================================================
    // Constructor 3
    // Parameterized Constructor (3 Parameters)
    //
    // Action:
    // Initializes all instance variables.
    //==========================================================================

    public Lab03_ConstructorOverloading(int id, String name, double salary) {

        System.out.println("Constructor 3 (id, name, salary) Called");

        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Prints the current object's data.
    //
    // Concept:
    // Instance methods can directly access instance variables because
    // they belong to the same object.
    //==========================================================================

    public void displayInfo() {

        System.out.println("--------------------------------");

        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Salary : " + salary);

        System.out.println("--------------------------------");
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates Constructor Overloading by creating objects
    // using different constructors.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Object Creation using Constructor 1
        //======================================================================

        System.out.println("========== Object 1 ==========");

        Lab03_ConstructorOverloading emp1 =
                new Lab03_ConstructorOverloading();

        emp1.displayInfo();


        //======================================================================
        // Object Creation using Constructor 2
        //======================================================================

        System.out.println("\n========== Object 2 ==========");

        Lab03_ConstructorOverloading emp2 =
                new Lab03_ConstructorOverloading(101, "John");

        emp2.displayInfo();


        //======================================================================
        // Object Creation using Constructor 3
        //======================================================================

        System.out.println("\n========== Object 3 ==========");

        Lab03_ConstructorOverloading emp3 =
                new Lab03_ConstructorOverloading(102, "Jane", 60000);

        emp3.displayInfo();
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is Constructor Overloading?
     * ------------------------------------------------------------------------
     * Constructor Overloading means defining multiple constructors
     * in the same class with different parameter lists.
     *
     * Java identifies the constructor based on:
     *
     * ✔ Number of parameters
     * ✔ Type of parameters
     * ✔ Order of parameters
     *
     * It is an example of Compile-Time Polymorphism.
     *
     * ------------------------------------------------------------------------
     * 2. Why Constructor Overloading?
     * ------------------------------------------------------------------------
     *
     * Different users may initialize an object differently.
     *
     * Example:
     *
     * Employee()
     * Employee(id, name)
     * Employee(id, name, salary)
     *
     * Instead of creating multiple methods like:
     *
     * initialize1()
     * initialize2()
     * initialize3()
     *
     * constructors provide a cleaner approach.
     *
     * ------------------------------------------------------------------------
     * 3. Constructor Resolution
     * ------------------------------------------------------------------------
     *
     * Java Compiler matches constructor during compile time.
     *
     * Example:
     *
     * new Employee();
     * → Calls Constructor()
     *
     * new Employee(101,"John");
     * → Calls Constructor(int,String)
     *
     * new Employee(101,"John",50000);
     * → Calls Constructor(int,String,double)
     *
     * ------------------------------------------------------------------------
     * 4. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * Constructor Overloading is widely used in Selenium Automation
     * Frameworks to provide different ways of initializing objects.
     *
     * Example 1: DriverFactory
     *
     * public class DriverFactory {
     *
     *     WebDriver driver;
     *
     *     // Default Browser
     *     public DriverFactory() {
     *         driver = new ChromeDriver();
     *     }
     *
     *     // Browser from TestNG XML
     *     public DriverFactory(String browser) {
     *         if(browser.equalsIgnoreCase("chrome")){
     *             driver = new ChromeDriver();
     *         }else if(browser.equalsIgnoreCase("edge")){
     *             driver = new EdgeDriver();
     *         }
     *     }
     * }
     *
     * ------------------------------------------------
     *
     * Example 2: LoginPage
     *
     * public class LoginPage {
     *
     *     WebDriver driver;
     *     WebDriverWait wait;
     *
     *     // Constructor 1
     *     public LoginPage(WebDriver driver){
     *         this.driver = driver;
     *     }
     *
     *     // Constructor 2
     *     public LoginPage(WebDriver driver,
     *                      WebDriverWait wait){
     *         this.driver = driver;
     *         this.wait = wait;
     *     }
     * }
     *
     * ------------------------------------------------
     *
     * Example 3: BaseTest
     *
     * public class BaseTest {
     *
     *     DriverFactory factory;
     *
     *     @BeforeClass
     *     @Parameters({"browser"})
     *     public void setUp(String browser){
     *
     *         factory = new DriverFactory(browser);
     *
     *         // or
     *         // factory = new DriverFactory();
     *     }
     * }
     *
     * ------------------------------------------------
     *
     * Example 4: API Client
     *
     * ApiClient client =
     *      new ApiClient(baseUrl);
     *
     * ApiClient client =
     *      new ApiClient(baseUrl, token);
     *
     * ------------------------------------------------
     *
     * Example 5: Database Utility
     *
     * DatabaseUtil db =
     *      new DatabaseUtil(url);
     *
     * DatabaseUtil db =
     *      new DatabaseUtil(url,
     *                       username,
     *                       password);
     *
     * ------------------------------------------------
     *
     * Benefits in Automation Frameworks
     *
     * ✔ Flexible Object Initialization
     *
     * ✔ Reusable Constructors
     *
     * ✔ Cleaner Framework Design
     *
     * ✔ Easier Dependency Injection
     *
     * ✔ Supports Multiple Test Execution Scenarios
     *
     * ✔ Reduces Duplicate Initialization Code
     *
     * ------------------------------------------------------------------------
     * 5. Constructor vs Method Overloading
     * ------------------------------------------------------------------------
     *
     * Constructor Overloading
     * -----------------------
     * • Same name as class
     * • No return type
     * • Called automatically during object creation
     *
     * Method Overloading
     * ------------------
     * • Method name can be anything
     * • Can return values
     * • Called explicitly
     *
     * ------------------------------------------------------------------------
     * 6. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. Can constructors be overloaded?
     * Answer:
     * Yes.
     *
     * Q2. Can constructors have different return types?
     * Answer:
     * No.
     * Constructors never have a return type.
     *
     * Q3. Can constructors have the same parameter list?
     * Answer:
     * No.
     * That causes a compile-time error.
     *
     * Q4. Is constructor overloading polymorphism?
     * Answer:
     * Yes.
     * It is Compile-Time (Static) Polymorphism.
     *
     * ------------------------------------------------------------------------
     * 7. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Keep constructors simple.
     *
     * ✔ Avoid writing complex business logic inside constructors.
     *
     * ✔ Use constructor overloading only when multiple object
     * initialization options are required.
     *
     * ✔ Initialize mandatory fields using parameterized constructors.
     *
     * ✔ Use meaningful parameter names.
     *
     * ✔ Prefer constructor chaining using this()
     * when constructors share common initialization logic.
     *
     * ------------------------------------------------------------------------
     * 8. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Constructor execution:
     *
     * O(1)
     *
     * Since constructors only initialize variables.
     *
     * ========================================================================
     */
}