package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab09_SingletonPattern
 * ============================================================================
 * Concept:
 * Singleton Pattern ensures that only ONE object of a class exists
 * throughout the lifetime of an application.
 *
 * Instead of allowing developers to create multiple objects using
 * the new keyword, Singleton provides a global access point
 * to the same object.
 *
 * Characteristics:
 *
 * 1. Private Constructor
 * 2. Private Static Instance Variable
 * 3. Public Static getInstance() Method
 *
 * Commonly used in:
 *
 * ✔ Selenium DriverManager
 * ✔ ConfigReader
 * ✔ ReportManager
 * ✔ Logger
 * ✔ Database Connection Manager
 *
 * ============================================================================
 */

public class Lab09_SingletonPattern {

    //==========================================================================
    // Static Instance Variable
    //
    // Concept:
    // Stores the ONLY object of this class.
    //
    // Initially:
    //
    // instance = null
    //
    // Object gets created only once.
    //==========================================================================

    private static Lab09_SingletonPattern instance;

    //==========================================================================
    // Instance Variable
    //
    // Belongs to the Singleton object.
    //==========================================================================

    private String name;


    //==========================================================================
    // Private Constructor
    //
    // Action:
    // Initializes Singleton object.
    //
    // Concept:
    // Since constructor is private,
    // nobody outside this class can create objects.
    //
    // Not Allowed:
    //
    // new Lab09_SingletonPattern();
    //
    // This is the core of Singleton Pattern.
    //==========================================================================

    private Lab09_SingletonPattern() {

        System.out.println("Singleton Instance Created");

        this.name = "Singleton";
    }


    //==========================================================================
    // getInstance()
    //
    // Action:
    // Returns the only object of this class.
    //
    // Concept:
    //
    // If object doesn't exist
    //      ↓
    // Create it.
    //
    // Else
    //      ↓
    // Return existing object.
    //
    // This guarantees only ONE object.
    //==========================================================================

    public static Lab09_SingletonPattern getInstance() {

        if (instance == null) {

            instance = new Lab09_SingletonPattern();
        }

        return instance;
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Displays object reference and object data.
    //
    // Concept:
    // If every object prints the same reference,
    // Singleton is working correctly.
    //==========================================================================

    public void displayInfo() {

        System.out.println("---------------------------------------");

        System.out.println("Object Reference : " + this);

        System.out.println("Name             : " + name);

        System.out.println("---------------------------------------");
    }


    //==========================================================================
    // setName()
    //
    // Action:
    // Updates Singleton object's name.
    //
    // Concept:
    // Since only one object exists,
    // changes made through one reference
    // are visible through every other reference.
    //==========================================================================

    public void setName(String name) {

        this.name = name;
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates Singleton Pattern.
    //
    // Execution Flow:
    //
    // getInstance()
    //       ↓
    // Object Created
    //       ↓
    // Subsequent calls return same object
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Getting First Singleton Object
        //======================================================================

        System.out.println("========== Singleton Object 1 ==========");

        Lab09_SingletonPattern singleton1 =
                Lab09_SingletonPattern.getInstance();

        singleton1.displayInfo();

        singleton1.setName("First Instance");


        //======================================================================
        // Getting Second Singleton Object
        //======================================================================

        System.out.println("\n========== Singleton Object 2 ==========");

        Lab09_SingletonPattern singleton2 =
                Lab09_SingletonPattern.getInstance();

        singleton2.displayInfo();


        //======================================================================
        // Getting Third Singleton Object
        //======================================================================

        System.out.println("\n========== Singleton Object 3 ==========");

        Lab09_SingletonPattern singleton3 =
                Lab09_SingletonPattern.getInstance();

        singleton3.displayInfo();


        //======================================================================
        // Verifying Singleton
        //======================================================================

        System.out.println("\n========== Verification ==========");

        System.out.println("singleton1 == singleton2 : "
                + (singleton1 == singleton2));

        System.out.println("singleton2 == singleton3 : "
                + (singleton2 == singleton3));

        System.out.println();

        System.out.println("Object HashCodes");

        System.out.println(singleton1.hashCode());

        System.out.println(singleton2.hashCode());

        System.out.println(singleton3.hashCode());

    }

//==========================================================================
// Senior SDET Concepts
//==========================================================================
    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is Singleton Pattern?
     * ------------------------------------------------------------------------
     *
     * Singleton Pattern is a Creational Design Pattern.
     *
     * It ensures that only ONE object of a class exists
     * throughout the application's lifecycle.
     *
     * Instead of allowing developers to create multiple objects,
     * Singleton provides one globally accessible instance.
     *
     * Example:
     *
     * Lab09_SingletonPattern obj =
     *      Lab09_SingletonPattern.getInstance();
     *
     * Object creation is completely controlled by the class itself.
     *
     * ------------------------------------------------------------------------
     * 2. Why Singleton Pattern?
     * ------------------------------------------------------------------------
     *
     * Some resources should exist only once.
     *
     * Examples:
     *
     * ✔ WebDriver
     * ✔ Extent Report
     * ✔ Configuration Reader
     * ✔ Logger
     * ✔ Database Connection Pool
     *
     * If every test creates new objects,
     * memory consumption increases and maintaining
     * shared resources becomes difficult.
     *
     * Singleton avoids these problems.
     *
     * ------------------------------------------------------------------------
     * 3. Object Creation Flow
     * ------------------------------------------------------------------------
     *
     * First Call:
     *
     * getInstance()
     *      ↓
     * instance == null
     *      ↓
     * new Singleton()
     *      ↓
     * Object Created
     *      ↓
     * Return Object
     *
     * ------------------------------------------------
     *
     * Second Call:
     *
     * getInstance()
     *      ↓
     * instance != null
     *      ↓
     * Return Existing Object
     *
     * No new object is created.
     *
     * ------------------------------------------------------------------------
     * 4. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * Singleton Pattern is one of the most widely used design patterns
     * in Selenium Automation Frameworks because certain framework
     * components should have only one shared instance.
     *
     * ================================================================
     * Example 1 : DriverManager Singleton
     * ================================================================
     *
     * public class DriverManager {
     *
     *     private static DriverManager instance;
     *
     *     private WebDriver driver;
     *
     *     private DriverManager(){
     *         driver = new ChromeDriver();
     *     }
     *
     *     public static DriverManager getInstance(){
     *
     *         if(instance == null){
     *             instance = new DriverManager();
     *         }
     *
     *         return instance;
     *     }
     *
     *     public WebDriver getDriver(){
     *         return driver;
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * private DriverManager()
     * -----------------------
     * Prevents developers from creating DriverManager objects
     * using the new keyword.
     *
     * ------------------------------------------------
     *
     * private static DriverManager instance
     * -------------------------------------
     * Holds the only DriverManager object.
     *
     * ------------------------------------------------
     *
     * getInstance()
     * -------------
     * Creates DriverManager only once.
     *
     * All future calls return the same object.
     *
     * ------------------------------------------------
     *
     * getDriver()
     * -----------
     * Returns the initialized WebDriver.
     *
     * ------------------------------------------------
     *
     * Usage
     * -----
     *
     * WebDriver driver =
     *      DriverManager.getInstance().getDriver();
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Single DriverManager instance.
     *
     * ✔ Centralized WebDriver management.
     *
     * ✔ Easy maintenance.
     *
     * ✔ Cleaner framework architecture.
     *
     * ================================================================
     * Example 2 : ConfigReader Singleton
     * ================================================================
     *
     * public class ConfigReader{
     *
     *     private static ConfigReader instance;
     *
     *     private Properties prop;
     *
     *     private ConfigReader(){
     *          loadProperties();
     *     }
     *
     *     public static ConfigReader getInstance(){
     *
     *         if(instance == null){
     *             instance = new ConfigReader();
     *         }
     *
     *         return instance;
     *     }
     *
     *     public String getProperty(String key){
     *         return prop.getProperty(key);
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * Configuration file is loaded only once.
     *
     * Every page class accesses
     * the same ConfigReader object.
     *
     * ------------------------------------------------
     *
     * Usage
     * -----
     *
     * String browser =
     *      ConfigReader.getInstance()
     *                  .getProperty("Browser");
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Configuration loaded once.
     *
     * ✔ Better performance.
     *
     * ✔ No duplicate file reading.
     *
     * ✔ Shared configuration across framework.
     *
     * ================================================================
     * Example 3 : Extent Report Manager
     * ================================================================
     *
     * public class ReportManager{
     *
     *     private static ExtentReports report;
     *
     *     private ReportManager(){}
     *
     *     public static ExtentReports getReport(){
     *
     *         if(report == null){
     *             report = new ExtentReports();
     *         }
     *
     *         return report;
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * Every test writes to one common report.
     *
     * Instead of creating multiple report files,
     * all tests share the same ExtentReports object.
     *
     * ------------------------------------------------
     *
     * Usage
     * -----
     *
     * ExtentReports report =
     *      ReportManager.getReport();
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Single HTML Report.
     *
     * ✔ Prevents duplicate reports.
     *
     * ✔ Centralized reporting.
     *
     * ✔ Saves memory.
     *
     * ================================================================
     * Example 4 : API Client Singleton
     * ================================================================
     *
     * public class ApiClient{
     *
     *     private static ApiClient client;
     *
     *     private ApiClient(){}
     *
     *     public static ApiClient getInstance(){
     *
     *         if(client == null){
     *             client = new ApiClient();
     *         }
     *
     *         return client;
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * One API client object manages
     * authentication,
     * tokens,
     * headers,
     * and reusable configurations.
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Shared authentication.
     *
     * ✔ Reusable HTTP client.
     *
     * ✔ Better performance.
     *
     * ================================================================
     * Example 5 : Logger Singleton
     * ================================================================
     *
     * public class LoggerManager{
     *
     *     private static Logger logger;
     *
     *     private LoggerManager(){}
     *
     *     public static Logger getLogger(){
     *          return logger;
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * All framework classes
     * use one logger instance.
     *
     * This produces consistent logs
     * throughout execution.
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Centralized logging.
     *
     * ✔ Easy debugging.
     *
     * ✔ Uniform log format.
     *
     * ------------------------------------------------------------------------
     * 5. Lazy Initialization vs Eager Initialization
     * ------------------------------------------------------------------------
     *
     * Lazy Initialization
     * -------------------
     *
     * Object created only when needed.
     *
     * Example:
     *
     * if(instance == null){
     *      instance = new Singleton();
     * }
     *
     * Saves memory.
     *
     * ------------------------------------------------
     *
     * Eager Initialization
     * --------------------
     *
     * Object created when class loads.
     *
     * private static Singleton instance =
     *      new Singleton();
     *
     * Faster access later,
     * but consumes memory even if unused.
     *
     * ------------------------------------------------------------------------
     * 6. Singleton vs Static Class
     * ------------------------------------------------------------------------
     *
     * Singleton
     * ----------
     * ✔ One object exists.
     * ✔ Can maintain object state.
     * ✔ Supports interfaces and inheritance.
     *
     * ------------------------------------------------
     *
     * Static Class
     * ------------
     * ✔ No objects.
     * ✔ Only static members.
     * ✔ Cannot maintain instance state.
     *
     * ------------------------------------------------------------------------
     * 7. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What is Singleton Pattern?
     *
     * Answer:
     * A design pattern that ensures only one object of a class exists
     * and provides global access to it.
     *
     * ------------------------------------------------
     *
     * Q2. Why is the constructor private?
     *
     * Answer:
     * To prevent external classes from creating new objects.
     *
     * ------------------------------------------------
     *
     * Q3. Where is Singleton used in Selenium?
     *
     * Answer:
     *
     * ✔ DriverManager
     * ✔ ConfigReader
     * ✔ ReportManager
     * ✔ Logger
     * ✔ Database Connections
     *
     * ------------------------------------------------
     *
     * Q4. What is Lazy Initialization?
     *
     * Answer:
     * Object is created only when requested for the first time.
     *
     * ------------------------------------------------
     *
     * Q5. Is this Singleton implementation thread-safe?
     *
     * Answer:
     * No.
     *
     * Multiple threads can create multiple objects simultaneously.
     *
     * Thread-safe implementations use:
     *
     * synchronized
     * Double-Checked Locking
     * Enum Singleton
     *
     * ------------------------------------------------------------------------
     * 8. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Keep constructor private.
     *
     * ✔ Expose object through getInstance().
     *
     * ✔ Prefer Lazy Initialization unless eager loading is required.
     *
     * ✔ Make Singleton thread-safe in parallel frameworks.
     *
     * ✔ Avoid storing unnecessary mutable state inside Singleton objects.
     *
     * ✔ Use Singleton only for shared resources.
     *
     * ------------------------------------------------------------------------
     * 9. Time Complexity
     * ------------------------------------------------------------------------
     *
     * getInstance()
     *
     * Best Case:
     *
     * O(1)
     *
     * Worst Case:
     *
     * O(1)
     *
     * Since it performs only one null check
     * and returns a reference.
     *
     * ========================================================================
     */
}