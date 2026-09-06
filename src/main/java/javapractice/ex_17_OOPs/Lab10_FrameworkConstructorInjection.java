package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab10_FrameworkConstructorInjection
 * ============================================================================
 * Concept:
 * Constructor Injection is a Dependency Injection (DI) technique where
 * required objects (dependencies) are provided through the constructor
 * instead of creating them inside the class.
 *
 * Benefits:
 * 1. Loose Coupling
 * 2. Better Testability
 * 3. Easier Maintenance
 * 4. Improved Reusability
 *
 * Constructor Injection is widely used in:
 *
 * • Selenium Automation Frameworks
 * • Spring Framework
 * • Playwright Frameworks
 * • REST Assured Frameworks
 * ============================================================================
 */

public class Lab10_FrameworkConstructorInjection {

    //==========================================================================
    // Database Class
    //
    // Represents a dependency.
    //==========================================================================

    static class Database {

        public void connect() {

            System.out.println("Database Connected");
        }

        public void disconnect() {

            System.out.println("Database Disconnected");
        }
    }


    //==========================================================================
    // Logger Class
    //
    // Another dependency.
    //==========================================================================

    static class Logger {

        public void log(String message) {

            System.out.println("[LOG] " + message);
        }
    }


    //==========================================================================
    // UserService
    //
    // Receives required dependencies through constructor.
    //
    // It DOES NOT create Database or Logger itself.
    //==========================================================================

    static class UserService {

        private Database database;

        private Logger logger;


        //======================================================================
        // Constructor Injection
        //
        // Action:
        // Injects dependencies into UserService.
        //
        // Concept:
        // Instead of:
        //
        // Database db = new Database();
        //
        // dependencies are passed from outside.
        //======================================================================

        public UserService(Database database,
                           Logger logger) {

            System.out.println("UserService Constructor (Dependency Injection)");

            this.database = database;
            this.logger = logger;
        }


        //======================================================================
        // createUser()
        //
        // Action:
        // Uses injected dependencies.
        //======================================================================

        public void createUser(String name) {

            logger.log("Creating User : " + name);

            database.connect();

            System.out.println("User Created : " + name);

            database.disconnect();
        }
    }


    //==========================================================================
    // main()
    //
    // Demonstrates Constructor Injection.
    //==========================================================================

    public static void main(String[] args) {

        System.out.println("========== Creating Dependencies ==========");

        Database db = new Database();

        Logger logger = new Logger();


        System.out.println("\n========== Injecting Dependencies ==========");

        UserService service =
                new UserService(db, logger);


        System.out.println("\n========== Creating Users ==========");

        service.createUser("John Doe");

        System.out.println();

        service.createUser("Jane Doe");
    }



//==========================================================================
// Senior SDET Concepts
//==========================================================================

/*
 * ========================================================================
 *                      Senior SDET Concepts
 * ========================================================================
 *
 * 1. What is Constructor Injection?
 * ------------------------------------------------------------------------
 *
 * Constructor Injection is a Dependency Injection technique
 * where required objects are passed through the constructor.
 *
 * Example:
 *
 * UserService service =
 *      new UserService(database, logger);
 *
 * UserService does not create Database or Logger.
 *
 * Instead,
 * another class provides them.
 *
 * ------------------------------------------------------------------------
 * 2. Why Constructor Injection?
 * ------------------------------------------------------------------------
 *
 * Without Constructor Injection:
 *
 * public UserService(){
 *     database = new Database();
 * }
 *
 * Problems:
 *
 * ✔ Tight Coupling
 * ✔ Difficult Testing
 * ✔ Difficult Mocking
 * ✔ Hard Maintenance
 *
 * With Constructor Injection:
 *
 * public UserService(Database db){
 *     this.database = db;
 * }
 *
 * Advantages:
 *
 * ✔ Loose Coupling
 * ✔ Easy Testing
 * ✔ Better Reusability
 * ✔ Easy Dependency Replacement
 *
 * ------------------------------------------------------------------------
 * 3. Dependency Injection Flow
 * ------------------------------------------------------------------------
 *
 * Database Object
 *
 *          ↓
 *
 * Logger Object
 *
 *          ↓
 *
 * UserService Constructor
 *
 *          ↓
 *
 * Dependencies Assigned
 *
 *          ↓
 *
 * Business Methods Use Them
 *
 * ------------------------------------------------------------------------
 * 4. Real-Time Automation Usage
 * ------------------------------------------------------------------------
 *
 * Constructor Injection is heavily used in Selenium Frameworks
 * to inject common dependencies into Page Objects, Utility Classes,
 * API clients, and service layers.
 *
 * Example 1: Page Object Constructor
 *
 * public class LoginPage {
 *
 *     private WebDriver driver;
 *
 *     public LoginPage(WebDriver driver) {
 *         this.driver = driver;
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * Instead of creating a new WebDriver inside LoginPage,
 * the existing driver created by DriverFactory/BaseTest is
 * passed into the constructor.
 *
 * Every page object works with the same browser session.
 *
 * Benefits:
 *
 * ✔ Avoids creating multiple browser instances.
 * ✔ Keeps browser session consistent across pages.
 * ✔ Makes Page Objects reusable.
 * ✔ Simplifies framework maintenance.
 *
 * ------------------------------------------------
 *
 * Example 2: BasePage Constructor
 *
 * public class BasePage {
 *
 *     protected WebDriver driver;
 *     protected WebDriverWait wait;
 *
 *     public BasePage(WebDriver driver,
 *                     WebDriverWait wait) {
 *         this.driver = driver;
 *         this.wait = wait;
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * BasePage receives commonly used framework objects through
 * constructor injection. Child page classes inherit these
 * initialized dependencies instead of creating them repeatedly.
 *
 * Benefits:
 *
 * ✔ Eliminates duplicate initialization code.
 * ✔ Centralizes WebDriver and Wait management.
 * ✔ Promotes code reuse through inheritance.
 * ✔ Makes page classes cleaner.
 *
 * ------------------------------------------------
 *
 * Example 3: API Service
 *
 * public class UserAPI {
 *
 *     private ApiClient client;
 *
 *     public UserAPI(ApiClient client){
 *         this.client = client;
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * The API client is created once and injected into service
 * classes. All API operations use the same client configuration,
 * authentication, and base URL.
 *
 * Benefits:
 *
 * ✔ Reuses API configuration.
 * ✔ Easier authentication handling.
 * ✔ Simplifies mocking during unit testing.
 * ✔ Better separation of concerns.
 * ------------------------------------------------
 *
 * Example 4: Database Repository
 *
 * public class EmployeeRepository {
 *
 *     private Database database;
 *
 *     public EmployeeRepository(Database database){
 *         this.database = database;
 *     }
 *
 *     public void saveEmployee(){
 *         database.connect();
 *         // Save Employee
 *         database.disconnect();
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * The Database object is created once and injected into the
 * repository class. Every database operation uses the same
 * configured connection object instead of creating a new
 * connection every time.
 *
 * Benefits:
 *
 * ✔ Centralized database configuration.
 * ✔ Better resource management.
 * ✔ Easy to replace database implementation.
 * ✔ Simplifies unit testing using mock databases.
 *
 * ------------------------------------------------
 *
 * Example 5: ConfigReader Injection
 *
 * public class LoginService {
 *
 *     private ConfigReader configReader;
 *
 *     public LoginService(ConfigReader configReader){
 *         this.configReader = configReader;
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * Configuration values are loaded once by ConfigReader and
 * injected into classes that need them. The service simply
 * consumes configuration instead of reading property files
 * multiple times.
 *
 * Benefits:
 *
 * ✔ Single source of configuration.
 * ✔ Avoids repeated file reading.
 * ✔ Faster execution.
 * ✔ Easier environment switching.
 *
 * ------------------------------------------------
 *
 * Example 6: Test Data Injection
 *
 * public class LoginTest {
 *
 *     private LoginPage loginPage;
 *
 *     public LoginTest(LoginPage loginPage){
 *         this.loginPage = loginPage;
 *     }
 * }
 *
 * Snippet Explanation:
 *
 * Test classes receive already initialized Page Objects instead
 * of creating them inside every test method.
 *
 * This keeps tests clean and focused only on validation logic.
 *
 * Benefits:
 *
 * ✔ Less object creation.
 * ✔ Cleaner test methods.
 * ✔ Improved code readability.
 * ✔ Easy maintenance.
 *
 * ------------------------------------------------------------------------
 * 5. Constructor Injection vs Setter Injection
 * ------------------------------------------------------------------------
 *
 * Constructor Injection
 * ---------------------
 *
 * ✔ Dependencies are mandatory.
 *
 * ✔ Object is fully initialized during creation.
 *
 * ✔ Recommended in Selenium Frameworks.
 *
 * Example:
 *
 * LoginPage page =
 *      new LoginPage(driver);
 *
 * ------------------------------------------------
 *
 * Setter Injection
 * ----------------
 *
 * Dependencies are assigned after object creation.
 *
 * Example:
 *
 * LoginPage page = new LoginPage();
 *
 * page.setDriver(driver);
 *
 * Less preferred because objects may remain partially initialized.
 *
 * ------------------------------------------------------------------------
 * 6. Constructor Injection vs Creating Objects Inside Class
 * ------------------------------------------------------------------------
 *
 * Without Injection
 * -----------------
 *
 * public LoginPage(){
 *     driver = new ChromeDriver();
 * }
 *
 * Problems:
 *
 * ✔ Tight Coupling
 * ✔ Difficult Testing
 * ✔ Hardcoded Dependency
 * ✔ Poor Reusability
 *
 * ------------------------------------------------
 *
 * With Constructor Injection
 * ---------------------------
 *
 * public LoginPage(WebDriver driver){
 *     this.driver = driver;
 * }
 *
 * Advantages:
 *
 * ✔ Loose Coupling
 * ✔ Better Maintainability
 * ✔ Easy Mocking
 * ✔ Better Testability
 *
 * ------------------------------------------------------------------------
 * 7. Interview Questions
 * ------------------------------------------------------------------------
 *
 * Q1. What is Constructor Injection?
 *
 * Answer:
 *
 * It is a Dependency Injection technique where required
 * dependencies are supplied through the constructor.
 *
 * ------------------------------------------------
 *
 * Q2. Why is Constructor Injection preferred?
 *
 * Answer:
 *
 * Because it creates loosely coupled, reusable,
 * maintainable and testable code.
 *
 * ------------------------------------------------
 *
 * Q3. What is Dependency Injection?
 *
 * Answer:
 *
 * Providing required objects from outside a class
 * instead of creating them inside the class.
 *
 * ------------------------------------------------
 *
 * Q4. Which frameworks heavily use Constructor Injection?
 *
 * Answer:
 *
 * ✔ Spring Framework
 * ✔ Selenium Automation Frameworks
 * ✔ Playwright Frameworks
 * ✔ REST Assured Frameworks
 * ✔ Microservice Applications
 *
 * ------------------------------------------------
 *
 * Q5. Constructor Injection or Setter Injection—which is better?
 *
 * Answer:
 *
 * Constructor Injection.
 *
 * Because mandatory dependencies are available immediately
 * after object creation.
 *
 * ------------------------------------------------------------------------
 * 8. Best Practices
 * ------------------------------------------------------------------------
 *
 * ✔ Prefer Constructor Injection for mandatory dependencies.
 *
 * ✔ Avoid creating dependencies using new inside business classes.
 *
 * ✔ Keep constructors simple and focused on dependency initialization.
 *
 * ✔ Inject shared framework objects like WebDriver, WebDriverWait,
 * Logger, ConfigReader, and API clients.
 *
 * ✔ Follow Dependency Inversion Principle (DIP) to build loosely
 * coupled automation frameworks.
 *
 * ✔ Use Constructor Injection with Page Object Model (POM)
 * for clean and maintainable Selenium code.
 *
 * ------------------------------------------------------------------------
 * 9. Time Complexity
 * ------------------------------------------------------------------------
 *
 * Constructor Injection:
 *
 * O(1)
 *
 * Since the constructor only assigns references to a fixed
 * number of dependency objects.
 *
 * The actual performance depends on the injected objects,
 * not on the injection mechanism itself.
 *
 * ========================================================================
 */
}
