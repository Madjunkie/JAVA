package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab08_PrivateConstructor
 * ============================================================================
 * Concept:
 * A Private Constructor is a constructor that can only be accessed
 * within the same class.
 *
 * It prevents object creation using the new keyword from outside
 * the class.
 *
 * Objects are usually created using a static factory method.
 *
 * Private constructors are commonly used in:
 *
 * 1. Singleton Design Pattern
 * 2. Factory Design Pattern
 * 3. Utility Classes
 * 4. Framework Initialization Classes
 * ============================================================================
 */

public class Lab08_PrivateConstructor {

    //==========================================================================
    // Instance Variables
    //
    // These variables belong to each object.
    //==========================================================================

    int id;
    String name;


    //==========================================================================
    // Private Constructor
    //
    // Action:
    // Initializes object variables.
    //
    // Concept:
    // Since this constructor is private,
    // objects cannot be created outside this class.
    //
    // Object creation is controlled using a static factory method.
    //==========================================================================

    private Lab08_PrivateConstructor(int id, String name) {

        System.out.println("Private Constructor Called");

        this.id = id;
        this.name = name;
    }


    //==========================================================================
    // createEmployee()
    //
    // Action:
    // Creates and returns a new object.
    //
    // Concept:
    // Static Factory Method.
    //
    // Instead of:
    //
    // new Employee(...)
    //
    // users call:
    //
    // Employee.createEmployee(...)
    //==========================================================================

    public static Lab08_PrivateConstructor createEmployee(int id,
                                                          String name) {

        System.out.println("Creating Employee using Static Factory Method");

        return new Lab08_PrivateConstructor(id, name);
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Displays employee details.
    //
    // Concept:
    // Instance method accessing instance variables.
    //==========================================================================

    public void displayInfo() {

        System.out.println("--------------------------------");

        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);

        System.out.println("--------------------------------");
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates object creation using a private constructor.
    //
    // Objects cannot be created directly.
    // They must be created through createEmployee().
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Direct Object Creation (Not Allowed)
        //======================================================================

        // Lab08_PrivateConstructor emp =
        //      new Lab08_PrivateConstructor(101,"John");
        //
        // Compile-Time Error
        // Constructor is private.


        //======================================================================
        // Creating Employee 1
        //======================================================================

        System.out.println("========== Employee 1 ==========");

        Lab08_PrivateConstructor emp1 =
                Lab08_PrivateConstructor.createEmployee(
                        101,
                        "John");

        emp1.displayInfo();


        //======================================================================
        // Creating Employee 2
        //======================================================================

        System.out.println("\n========== Employee 2 ==========");

        Lab08_PrivateConstructor emp2 =
                Lab08_PrivateConstructor.createEmployee(
                        102,
                        "Jane");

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
     * 1. What is a Private Constructor?
     * ------------------------------------------------------------------------
     *
     * A constructor declared using the private keyword.
     *
     * Example:
     *
     * private Employee(){
     *
     * }
     *
     * It cannot be called outside the class.
     *
     * ------------------------------------------------------------------------
     * 2. Why Use a Private Constructor?
     * ------------------------------------------------------------------------
     *
     * To control object creation.
     *
     * Prevent developers from creating unnecessary objects.
     *
     * Instead of:
     *
     * new Employee();
     *
     * we expose a static method.
     *
     * Example:
     *
     * Employee.createEmployee();
     *
     * ------------------------------------------------------------------------
     * 3. Object Creation Flow
     * ------------------------------------------------------------------------
     *
     * Employee.createEmployee(...)
     *
     *          ↓
     *
     * Static Factory Method
     *
     *          ↓
     *
     * Private Constructor
     *
     *          ↓
     *
     * Object Created
     *
     * ------------------------------------------------------------------------
     * 4. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * Private constructors are heavily used in Selenium Automation
     * Frameworks to restrict object creation and ensure controlled access.
     *
     * Instead of allowing every test class to create new objects,
     * frameworks expose static methods such as getInstance(),
     * getDriver(), or getReport().
     *
     * ================================================================
     * Example 1 : Singleton DriverManager
     * ================================================================
     *
     * public class DriverManager {
     *
     *     private static DriverManager instance;
     *
     *     private WebDriver driver;
     *
     *     // Private constructor
     *     private DriverManager() {
     *         driver = new ChromeDriver();
     *     }
     *
     *     public static DriverManager getInstance() {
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
     * Prevents any class from calling:
     *
     * new DriverManager();
     *
     * Only DriverManager itself can create the object.
     *
     * ------------------------------------------------
     *
     * private static DriverManager instance
     * -------------------------------------
     * Stores a single DriverManager object.
     *
     * Every test class shares this instance.
     *
     * ------------------------------------------------
     *
     * getInstance()
     * -------------
     * Checks whether DriverManager already exists.
     *
     * If not,
     * it creates one.
     *
     * Otherwise,
     * it returns the existing object.
     *
     * This guarantees only ONE DriverManager object.
     *
     * ------------------------------------------------
     *
     * getDriver()
     * -----------
     * Returns the initialized WebDriver object
     * to the calling test class.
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
     * ✔ Only one DriverManager object exists.
     *
     * ✔ Prevents multiple browser initialization.
     *
     * ✔ Centralizes driver creation.
     *
     * ✔ Easy maintenance.
     *
     * ✔ Used in enterprise automation frameworks.
     *
     * ================================================================
     * Example 2 : ReportManager
     * ================================================================
     *
     * public class ReportManager {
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
     * ReportManager should never be instantiated.
     *
     * Every test should write to the SAME Extent Report.
     *
     * Therefore,
     * object creation is restricted using
     * a private constructor.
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
     * ✔ Single report throughout execution.
     *
     * ✔ Prevents duplicate reports.
     *
     * ✔ Saves memory.
     *
     * ✔ Centralized reporting.
     *
     * ================================================================
     * Example 3 : ConfigReader Utility
     * ================================================================
     *
     * public class ConfigReader {
     *
     *     private ConfigReader(){}
     *
     *     public static String getProperty(String key){
     *         return prop.getProperty(key);
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * ConfigReader only exposes static utility methods.
     *
     * No object is required.
     *
     * Therefore,
     *
     * new ConfigReader();
     *
     * is prevented using a private constructor.
     *
     * ------------------------------------------------
     *
     * Usage
     * -----
     *
     * String browser =
     *      ConfigReader.getProperty("Browser");
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ No unnecessary objects.
     *
     * ✔ Easy global access.
     *
     * ✔ Cleaner utility class.
     *
     * ✔ Reduced memory usage.
     *
     * ================================================================
     * Example 4 : Screenshot Utility
     * ================================================================
     *
     * public class ScreenshotUtil {
     *
     *     private ScreenshotUtil(){}
     *
     *     public static void capture(WebDriver driver){
     *          // Capture Screenshot
     *     }
     * }
     *
     * -------------------------
     * Explanation
     * -------------------------
     *
     * ScreenshotUtil contains only helper methods.
     *
     * Since there is no instance data,
     * object creation is unnecessary.
     *
     * Hence,
     * the constructor is private.
     *
     * ------------------------------------------------
     *
     * Usage
     * -----
     *
     * ScreenshotUtil.capture(driver);
     *
     * ------------------------------------------------
     *
     * Benefits
     * --------
     *
     * ✔ Cleaner code.
     *
     * ✔ Utility class cannot be instantiated.
     *
     * ✔ Memory efficient.
     *
     * ✔ Common practice in Selenium frameworks.
     * ------------------------------------------------------------------------
     * 5. Private Constructor vs Public Constructor
     * ------------------------------------------------------------------------
     *
     * Public Constructor
     * ------------------
     * ✔ Anyone can create objects.
     *
     * Example:
     *
     * Employee emp = new Employee();
     *
     * ------------------------------------------------
     *
     * Private Constructor
     * -------------------
     * ✔ Object creation restricted.
     *
     * Objects are created only through
     * static methods.
     *
     * ------------------------------------------------------------------------
     * 6. Design Patterns Using Private Constructors
     * ------------------------------------------------------------------------
     *
     * ✔ Singleton Pattern
     *
     * Only one object exists.
     *
     * ------------------------------------------------
     *
     * ✔ Factory Pattern
     *
     * Factory decides which object to create.
     *
     * ------------------------------------------------
     *
     * ✔ Utility Classes
     *
     * Math
     * ConfigReader
     * ScreenshotUtil
     * ReportManager
     *
     * ------------------------------------------------------------------------
     * 7. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. Why use a private constructor?
     *
     * Answer:
     * To prevent object creation from outside the class and control
     * instantiation.
     *
     * ------------------------------------------------
     *
     * Q2. Which design pattern commonly uses a private constructor?
     *
     * Answer:
     *
     * Singleton Pattern.
     *
     * ------------------------------------------------
     *
     * Q3. Can we create an object of a class with a private constructor?
     *
     * Answer:
     *
     * Yes.
     *
     * But only from inside the same class or through a public static
     * factory method.
     *
     * ------------------------------------------------
     *
     * Q4. Why do utility classes have private constructors?
     *
     * Answer:
     *
     * Utility classes contain only static methods.
     * Creating objects is unnecessary.
     *
     * ------------------------------------------------------------------------
     * 8. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Use private constructors for Singleton classes.
     *
     * ✔ Use static factory methods for controlled object creation.
     *
     * ✔ Prevent unnecessary object creation for utility classes.
     *
     * ✔ Keep helper classes non-instantiable when they only expose
     * static methods.
     *
     * ✔ Use meaningful factory method names like:
     *
     * create()
     * getInstance()
     * getDriver()
     * getReport()
     *
     * ------------------------------------------------------------------------
     * 9. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Constructor Invocation:
     *
     * O(1)
     *
     * Static Factory Method:
     *
     * O(1)
     *
     * Since only a fixed number of variables are initialized.
     *
     * ========================================================================
     */
}