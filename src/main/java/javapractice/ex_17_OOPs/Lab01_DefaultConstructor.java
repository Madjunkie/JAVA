package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab01_DefaultConstructor
 * Concept:
 * Demonstrates the use of a Default Constructor in Java.
 *
 * A constructor is a special method that is automatically called whenever
 * an object is created using the 'new' keyword.
 *
 * If no constructor is written by the programmer, Java automatically provides
 * a default constructor (only if no other constructor exists).
 *
 * In this example, we have explicitly written our own default constructor.
 * ============================================================================
 */
public class Lab01_DefaultConstructor {

    //======================================================================
    // Instance Variables
    // Concept:
    // These variables belong to each object of the class.
    // Every object gets its own copy.
    //======================================================================

    int id;
    String name;
    double salary;


    //======================================================================
    // Default Constructor
    // Concept:
    // A constructor with no parameters is called a Default Constructor.
    //
    // Purpose:
    // • Initialize object data.
    // • Execute code during object creation.
    // • Set default values.
    //
    // Constructor Rules:
    // ✔ Same name as class.
    // ✔ No return type.
    // ✔ Automatically called during object creation.
    //======================================================================

    public Lab01_DefaultConstructor() {

        System.out.println("========== Default Constructor ==========");

        System.out.println("Default Constructor Called");

        // Initializing instance variables
        id = 0;
        name = "Unknown";
        salary = 0.0;
    }


    //======================================================================
    // displayInfo()
    // Concept:
    // A normal instance method used to display object details.
    //
    // This method is called explicitly using the object reference.
    //======================================================================

    public void displayInfo() {

        System.out.println("\n========== Employee Details ==========");

        System.out.println("Employee ID      : " + id);

        System.out.println("Employee Name    : " + name);

        System.out.println("Employee Salary  : " + salary);
    }


    //======================================================================
    // main()
    // Concept:
    // Entry point of the Java application.
    //
    // Demonstrates object creation using the default constructor.
    //======================================================================

    public static void main(String[] args) {

        //==================================================================
        // Creating First Object
        // Action:
        // Memory is allocated in Heap.
        // Constructor is automatically invoked.
        //==================================================================

        System.out.println("========== Creating Employee 1 ==========");

        Lab01_DefaultConstructor emp1 = new Lab01_DefaultConstructor();

        emp1.displayInfo();


        //==================================================================
        // Creating Second Object
        // Action:
        // Another independent object is created.
        // Constructor executes again.
        //==================================================================

        System.out.println("\n========== Creating Employee 2 ==========");

        Lab01_DefaultConstructor emp2 = new Lab01_DefaultConstructor();

        emp2.displayInfo();
    }


    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. What is a Constructor?
     * ---------------------------------------------------------------
     * A constructor is a special method that executes automatically
     * whenever an object is created.
     *
     * Example:
     *
     * Employee emp = new Employee();
     *
     * Constructor execution:
     * Employee()
     *
     * ---------------------------------------------------------------
     * 2. Default Constructor
     * ---------------------------------------------------------------
     * A constructor without parameters.
     *
     * There are two types:
     *
     * ✔ Compiler Generated Default Constructor
     *    - Created automatically if no constructor exists.
     *
     * ✔ User Defined Default Constructor
     *    - Written explicitly by the programmer.
     *
     * This example demonstrates a User Defined Default Constructor.
     *
     * ---------------------------------------------------------------
     * 3. Object Creation Process
     * ---------------------------------------------------------------
     *
     * Lab01_DefaultConstructor emp =
     *         new Lab01_DefaultConstructor();
     *
     * Execution Flow:
     *
     * Step 1:
     * JVM allocates memory in the Heap.
     *
     * Step 2:
     * Instance variables receive default values.
     *
     * int → 0
     * double → 0.0
     * boolean → false
     * String → null
     *
     * Step 3:
     * Constructor executes.
     *
     * Step 4:
     * Constructor assigns custom values.
     *
     * Step 5:
     * Reference variable points to the object.
     *
     * ---------------------------------------------------------------
     * 4. Constructor vs Method
     * ---------------------------------------------------------------
     *
     * Constructor
     * -------------------------
     * ✔ Same name as class
     * ✔ No return type
     * ✔ Executes automatically
     * ✔ Used for initialization
     *
     * Method
     * -------------------------
     * ✔ Can have any name
     * ✔ Has return type/void
     * ✔ Called explicitly
     * ✔ Performs business logic
     *
     * ---------------------------------------------------------------
     * 5. Why Constructors are Important?
     * ---------------------------------------------------------------
     *
     * Constructors ensure every object starts with a valid state.
     *
     * Example:
     *
     * Employee ID = 0
     * Name = Unknown
     * Salary = 0.0
     *
     * Instead of leaving variables uninitialized.
     *
     * ---------------------------------------------------------------
     * 6. Real-Time Automation Usage (Selenium + Java + TestNG)
     * ---------------------------------------------------------------
     *
     * Constructors are one of the most frequently used concepts in
     * Selenium Automation Frameworks. They are used to initialize
     * objects with required dependencies such as WebDriver, Waits,
     * Page Objects, API clients, configuration readers, and reports.
     *
     * ----------------------------------------------------------------
     * Example 1: Driver Initialization
     * ----------------------------------------------------------------
     *
     * public class DriverFactory {
     *
     *     WebDriver driver;
     *
     *     public DriverFactory() {
     *         driver = new ChromeDriver();
     *     }
     *
     *     public WebDriver getDriver() {
     *         return driver;
     *     }
     * }
     *
     * DriverFactory driverFactory = new DriverFactory();
     * WebDriver driver = driverFactory.getDriver();
     *
     * Purpose:
     * Constructor automatically initializes the browser whenever a
     * DriverFactory object is created.
     *
     * ----------------------------------------------------------------
     * Example 2: Page Object Model (POM)
     * ----------------------------------------------------------------
     *
     * public class LoginPage {
     *
     *     WebDriver driver;
     *
     *     public LoginPage(WebDriver driver) {
     *         this.driver = driver;
     *     }
     *
     *     public void login(String username, String password) {
     *         // Login Implementation
     *     }
     * }
     *
     * LoginPage loginPage = new LoginPage(driver);
     *
     * Purpose:
     * Constructor receives the WebDriver from the test class and
     * shares the same browser session across all page methods.
     *
     * ----------------------------------------------------------------
     * Example 3: Base Test Class
     * ----------------------------------------------------------------
     *
     * public class BaseTest {
     *
     *     protected WebDriver driver;
     *
     *     public BaseTest() {
     *         driver = DriverFactory.initDriver("chrome");
     *     }
     * }
     *
     * public class LoginTest extends BaseTest {
     *
     *     @Test
     *     public void verifyLogin() {
     *         driver.get("https://opensource-demo.orangehrmlive.com/");
     *     }
     * }
     *
     * Purpose:
     * Every test class automatically receives a ready-to-use WebDriver.
     *
     * ----------------------------------------------------------------
     * Example 4: Utility Class Initialization
     * ----------------------------------------------------------------
     *
     * public class ExcelReader {
     *
     *     Workbook workbook;
     *
     *     public ExcelReader(String filePath) {
     *         // Open workbook
     *     }
     * }
     *
     * ExcelReader reader = new ExcelReader("TestData.xlsx");
     *
     * Purpose:
     * Constructor loads Excel data once during object creation.
     *
     * ----------------------------------------------------------------
     * Example 5: API Automation (Rest Assured)
     * ----------------------------------------------------------------
     *
     * public class BaseAPI {
     *
     *     RequestSpecification request;
     *
     *     public BaseAPI() {
     *         request = RestAssured.given();
     *     }
     * }
     *
     * BaseAPI api = new BaseAPI();
     *
     * Purpose:
     * Common API configuration is initialized only once.
     *
     * ----------------------------------------------------------------
     * Example 6: Report Initialization
     * ----------------------------------------------------------------
     *
     * public class ReportManager {
     *
     *     ExtentReports report;
     *
     *     public ReportManager() {
     *         report = new ExtentReports();
     *     }
     * }
     *
     * ReportManager manager = new ReportManager();
     *
     * Purpose:
     * Reporting is initialized automatically before test execution.
     *
     * ---------------------------------------------------------------
     * 7. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Can a constructor return a value?
     *
     * No.
     *
     * Constructors never have a return type.
     *
     * ---------------------------------------------------------------
     *
     * Q2. Can constructors be overloaded?
     *
     * Yes.
     *
     * A class can have multiple constructors with different parameters.
     *
     * ---------------------------------------------------------------
     *
     * Q3. What happens if we don't write a constructor?
     *
     * Java automatically creates a compiler-generated default constructor,
     * provided no other constructor exists.
     *
     * ---------------------------------------------------------------
     *
     * Q4. Is a constructor inherited?
     *
     * No.
     *
     * Constructors are not inherited.
     *
     * ---------------------------------------------------------------
     *
     * Q5. How many times is a constructor executed?
     *
     * Once for every object created.
     *
     * Two objects → Constructor executes twice.
     *
     * ---------------------------------------------------------------
     * 8. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Keep constructors focused on object initialization.
     *
     * ✔ Avoid complex business logic inside constructors.
     *
     * ✔ Use constructor overloading for different initialization needs.
     *
     * ✔ Use dependency injection through constructors in automation
     * frameworks.
     *
     * ✔ Initialize mandatory fields inside constructors.
     *
     * ===============================================================
     */
}