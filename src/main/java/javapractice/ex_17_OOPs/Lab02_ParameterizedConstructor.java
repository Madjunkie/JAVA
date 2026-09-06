package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab02_ParameterizedConstructor
 * Concept:
 * Demonstrates the use of a Parameterized Constructor in Java.
 *
 * A Parameterized Constructor accepts values (arguments) during object creation
 * and initializes the object with those values.
 *
 * This allows every object to have different data at the time of creation.
 * ============================================================================
 */
public class Lab02_ParameterizedConstructor {

    //======================================================================
    // Instance Variables
    // Concept:
    // These variables belong to each object.
    // Every object created will have its own copy of these variables.
    //======================================================================

    int id;
    String name;
    double salary;


    //======================================================================
    // Parameterized Constructor
    // Concept:
    // A constructor that accepts parameters is called a
    // Parameterized Constructor.
    //
    // Purpose:
    // • Initialize object with user-defined values.
    // • Avoid assigning values separately after object creation.
    // • Create objects with different states.
    //
    // "this" Keyword:
    // this.id = id;
    //
    // Left Side  -> Instance Variable
    // Right Side -> Local Variable (Parameter)
    //======================================================================

    public Lab02_ParameterizedConstructor(int id, String name, double salary) {

        System.out.println("========== Parameterized Constructor ==========");

        System.out.println("Parameterized Constructor Called");

        // Initializing object variables
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    //======================================================================
    // displayInfo()
    // Concept:
    // Displays the current object's information.
    //
    // This method is called using the object reference.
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
    // Entry point of the Java program.
    //
    // Demonstrates object creation using a Parameterized Constructor.
    //======================================================================

    public static void main(String[] args) {

        //==================================================================
        // Creating First Object
        // Action:
        // Memory is allocated in Heap.
        // Constructor is invoked with values.
        //==================================================================

        System.out.println("========== Creating Employee 1 ==========");

        Lab02_ParameterizedConstructor emp1 =
                new Lab02_ParameterizedConstructor(101, "John", 50000);

        emp1.displayInfo();


        //==================================================================
        // Creating Second Object
        // Action:
        // Another independent object is created with different values.
        //==================================================================

        System.out.println("\n========== Creating Employee 2 ==========");

        Lab02_ParameterizedConstructor emp2 =
                new Lab02_ParameterizedConstructor(102, "Jane", 60000);

        emp2.displayInfo();
    }


    //======================================================================
    // Senior SDET Concepts
    //======================================================================

    /*
     * ===================== Senior SDET Concepts =====================
     *
     * 1. What is a Parameterized Constructor?
     * ---------------------------------------------------------------
     * A Parameterized Constructor accepts values during object creation.
     *
     * It allows every object to be initialized with different data.
     *
     * Example:
     *
     * Employee emp =
     *      new Employee(101, "John", 50000);
     *
     * ---------------------------------------------------------------
     * 2. Why use a Parameterized Constructor?
     * ---------------------------------------------------------------
     * Instead of writing:
     *
     * Employee emp = new Employee();
     * emp.id = 101;
     * emp.name = "John";
     * emp.salary = 50000;
     *
     * We directly initialize:
     *
     * Employee emp =
     *      new Employee(101, "John", 50000);
     *
     * Advantages:
     * ✔ Cleaner code
     * ✔ Less chance of missing initialization
     * ✔ Better object consistency
     *
     * ---------------------------------------------------------------
     * 3. Understanding the 'this' Keyword
     * ---------------------------------------------------------------
     *
     * this.id = id;
     *
     * Left Side:
     * Instance Variable
     *
     * Right Side:
     * Constructor Parameter
     *
     * "this" refers to the current object.
     *
     * Example:
     *
     * this.name = name;
     *
     * Means:
     * Current object's name = parameter name.
     *
     * ---------------------------------------------------------------
     * 4. Object Creation Flow
     * ---------------------------------------------------------------
     *
     * Employee emp =
     *      new Employee(101, "John", 50000);
     *
     * Step 1:
     * JVM allocates memory in Heap.
     *
     * Step 2:
     * Constructor is called automatically.
     *
     * Step 3:
     * Passed values are assigned to instance variables.
     *
     * Step 4:
     * Object reference points to the created object.
     *
     * ---------------------------------------------------------------
     * 5. Constructor vs Setter Methods
     * ---------------------------------------------------------------
     *
     * Constructor
     * ------------------------
     * ✔ Initializes object during creation.
     * ✔ Mandatory values.
     *
     * Setter Method
     * ------------------------
     * ✔ Updates object after creation.
     * ✔ Optional values.
     *
     * ---------------------------------------------------------------
     * 6. Real-Time Automation Usage (Selenium + Java + TestNG)
     * ---------------------------------------------------------------
     *
     * Parameterized constructors are one of the most widely used concepts
     * in Selenium Automation Frameworks. They help inject required
     * dependencies (objects) during object creation, making the framework
     * modular, reusable, and easy to maintain.
     *
     * ----------------------------------------------------------------
     * Example 1: Page Object Model (POM)
     * ----------------------------------------------------------------
     *
     * public class LoginPage {
     *
     *     private WebDriver driver;
     *
     *     public LoginPage(WebDriver driver) {
     *         this.driver = driver;
     *     }
     *
     *     public void login(String username, String password) {
     *         driver.findElement(By.id("username")).sendKeys(username);
     *         driver.findElement(By.id("password")).sendKeys(password);
     *         driver.findElement(By.id("loginBtn")).click();
     *     }
     * }
     *
     * LoginPage loginPage = new LoginPage(driver);
     *
     * Purpose:
     * The constructor receives the WebDriver instance so every page object
     * works on the same browser session.
     *
     * ----------------------------------------------------------------
     * Example 2: DriverFactory
     * ----------------------------------------------------------------
     *
     * public class DriverFactory {
     *
     *     private WebDriver driver;
     *
     *     public DriverFactory(String browser) {
     *
     *         if(browser.equalsIgnoreCase("chrome")) {
     *             driver = new ChromeDriver();
     *         }
     *         else if(browser.equalsIgnoreCase("edge")) {
     *             driver = new EdgeDriver();
     *         }
     *     }
     *
     *     public WebDriver getDriver() {
     *         return driver;
     *     }
     * }
     *
     * DriverFactory factory = new DriverFactory("chrome");
     *
     * Purpose:
     * Browser type is supplied during object creation, allowing
     * cross-browser execution without changing the class.
     *
     * ----------------------------------------------------------------
     * Example 3: BaseTest Initialization
     * ----------------------------------------------------------------
     *
     * public class BaseTest {
     *
     *     protected LoginPage loginPage;
     *
     *     @BeforeClass
     *     public void setUp() {
     *         WebDriver driver = DriverFactory.initDriver("chrome");
     *         loginPage = new LoginPage(driver);
     *     }
     * }
     *
     * Purpose:
     * Required objects are initialized once before test execution.
     *
     * ----------------------------------------------------------------
     * Example 4: API Automation (Rest Assured)
     * ----------------------------------------------------------------
     *
     * public class ApiClient {
     *
     *     private String baseUrl;
     *
     *     public ApiClient(String baseUrl) {
     *         this.baseUrl = baseUrl;
     *     }
     *
     *     public Response getUsers() {
     *         return RestAssured
     *                 .given()
     *                 .baseUri(baseUrl)
     *                 .get("/users");
     *     }
     * }
     *
     * ApiClient api = new ApiClient("https://reqres.in/api");
     *
     * Purpose:
     * Different environments (QA, UAT, PROD) can be passed while creating
     * the API client object.
     *
     * ----------------------------------------------------------------
     * Example 5: Reading Configuration
     * ----------------------------------------------------------------
     *
     * public class ConfigReader {
     *
     *     private String configFile;
     *
     *     public ConfigReader(String configFile) {
     *         this.configFile = configFile;
     *     }
     * }
     *
     * ConfigReader config =
     *         new ConfigReader("config.properties");
     *
     * Purpose:
     * Different configuration files can be loaded dynamically for
     * different environments.
     *
     * ----------------------------------------------------------------
     * Example 6: Database Utility
     * ----------------------------------------------------------------
     *
     * public class DatabaseManager {
     *
     *     public DatabaseManager(String url,
     *                            String username,
     *                            String password) {
     *
     *         // Establish Database Connection
     *     }
     * }
     *
     * DatabaseManager db =
     *         new DatabaseManager(dbUrl, user, pass);
     *
     * Purpose:
     * Database credentials are injected during object creation instead of
     * hardcoding values.
     * ---------------------------------------------------------------
     * 7. Interview Questions
     * ---------------------------------------------------------------
     *
     * Q1. Why use a Parameterized Constructor?
     *
     * To initialize objects with different values during creation.
     *
     * ---------------------------------------------------------------
     *
     * Q2. What is the purpose of the 'this' keyword?
     *
     * It refers to the current object and differentiates instance
     * variables from constructor parameters.
     *
     * ---------------------------------------------------------------
     *
     * Q3. Can a class have both Default and Parameterized Constructors?
     *
     * Yes.
     *
     * This is called Constructor Overloading.
     *
     * ---------------------------------------------------------------
     *
     * Q4. Can constructors be inherited?
     *
     * No.
     *
     * Constructors are not inherited by subclasses.
     *
     * ---------------------------------------------------------------
     *
     * Q5. Can we overload constructors?
     *
     * Yes.
     *
     * Multiple constructors can exist with different parameter lists.
     *
     * ---------------------------------------------------------------
     * 8. Best Practices
     * ---------------------------------------------------------------
     *
     * ✔ Use parameterized constructors for mandatory fields.
     *
     * ✔ Use meaningful parameter names.
     *
     * ✔ Use the "this" keyword when parameter names match instance variables.
     *
     * ✔ Keep constructors simple and focused on initialization.
     *
     * ✔ Use constructor overloading instead of creating multiple initialization methods.
     *
     * ===============================================================
     */
}