package javapractice.ex_21_OOPs_Encapsulation;

/**
 * ============================================================================
 * Lab190_REAL_BANK
 * ============================================================================
 * Concept:
 * Demonstrates Encapsulation using a real-time Banking example.
 *
 * Encapsulation means:
 * ✔ Keeping data private inside a class.
 * ✔ Providing controlled access through public methods.
 * ✔ Protecting sensitive data from direct modification.
 * ✔ Adding validation/business rules before changing data.
 *
 * In this example:
 *
 * name and bal are private.
 *
 * They cannot be accessed directly from outside ICICIBank.
 *
 * Access is provided through:
 * ✔ Getter methods
 * ✔ Setter methods
 *
 * The balance setter also contains authorization logic.
 *
 * Only a cashier is allowed to modify the balance.
 * ============================================================================
 */

public class Lab190_REAL_BANK {

    //==========================================================================
    // main()
    //
    // Purpose:
    // Demonstrates how encapsulation provides controlled access to
    // private banking information.
    //
    // Flow:
    //
    // Object Creation
    //        ↓
    // Private Data
    //        ↓
    // Getter / Setter
    //        ↓
    // Validation / Authorization
    //        ↓
    // Data Updated or Rejected
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Customer Object
        //
        // Creates an ICICIBank object for Amit.
        //
        // name = Amit
        // balance = 100
        //======================================================================

        ICICIBank amit = new ICICIBank("Amit", 100);

        //======================================================================
        // Reading Balance
        //
        // Direct access is not allowed:
        //
        // System.out.println(amit.bal);
        //
        // Because bal is private.
        //
        // Instead, getBal() provides controlled access.
        //======================================================================

        long bal = amit.getBal();

        System.out.println("Amit Balance : " + bal);


        //======================================================================
        // Customer Trying to Modify Balance
        //
        // false means the person is NOT a cashier.
        //
        // setBal() checks authorization before modifying the balance.
        //
        // Expected:
        //
        // Balance should NOT be modified.
        //======================================================================

        amit.setBal(200, false);

        System.out.println("Amit Balance After Unauthorized Update : "
                + amit.getBal());


        //======================================================================
        // Cashier Object
        //
        // Creates another bank object representing a cashier account.
        //======================================================================

        ICICIBank cashier = new ICICIBank("Cash", 100);


        //======================================================================
        // Cashier Updating Balance
        //
        // true means the user is a cashier.
        //
        // setBal() allows the balance modification.
        //======================================================================

        cashier.setBal(200, true);

        System.out.println("Cashier Balance After Update : "
                + cashier.getBal());
    }
}


/**
 * ============================================================================
 * ICICIBank
 * ============================================================================
 * Purpose:
 * Represents a simplified bank account.
 *
 * Encapsulation is implemented by making the fields private.
 *
 * Instead of allowing:
 *
 * object.bal
 *
 * the class controls access using:
 *
 * getBal()
 * setBal()
 *
 * This allows the class to protect its internal state.
 * ============================================================================
 */

class ICICIBank {

    //==========================================================================
    // Private Instance Variables
    //
    // private means:
    //
    // These variables can be accessed directly only inside ICICIBank.
    //
    // Outside classes must use methods to access them.
    //==========================================================================

    private String name;

    private long bal;


    //==========================================================================
    // getName()
    //
    // Purpose:
    // Returns the customer's name.
    //
    // Concept:
    // Getter method.
    //
    // Why?
    // Provides controlled read access to private data.
    //==========================================================================

    public String getName() {

        return name;
    }


    //==========================================================================
    // setName()
    //
    // Purpose:
    // Updates the customer's name.
    //
    // Concept:
    // Setter method.
    //
    // Why?
    // Provides controlled write access to private data.
    //==========================================================================

    public void setName(String name) {

        this.name = name;
    }


    //==========================================================================
    // getBal()
    //
    // Purpose:
    // Returns the current bank balance.
    //
    // Concept:
    // Getter method.
    //
    // Important:
    // The balance remains private.
    //
    // Users can read it only through this method.
    //==========================================================================

    public long getBal() {

        return bal;
    }


    //==========================================================================
    // setBal()
    //
    // Purpose:
    // Updates the bank balance.
    //
    // Parameters:
    //
    // bal
    //     New balance value.
    //
    // isCashier
    //     Determines whether the caller has permission to modify
    //     the balance.
    //
    // Concept:
    // This is more than a simple setter.
    //
    // It contains business/authorization logic.
    //
    // Only a cashier is allowed to update the balance.
    //==========================================================================

    public void setBal(long bal, boolean isCashier) {

        //======================================================================
        // Authorization Check
        //
        // If the caller is a cashier:
        //
        // Allow balance modification.
        //======================================================================

        if (isCashier) {

            this.bal = bal;

        } else {

            //==================================================================
            // Unauthorized Access
            //
            // Balance remains unchanged.
            //==================================================================

            System.out.println("Not allowed to modify the balance");
        }
    }


    //==========================================================================
    // Constructor
    //
    // Purpose:
    // Initializes a new ICICIBank object.
    //
    // Parameters:
    //
    // name -> Customer name
    // bal  -> Initial balance
    //
    // this.name = name
    //
    // Left side:
    // Instance variable
    //
    // Right side:
    // Constructor parameter
    //==========================================================================

    public ICICIBank(String name, long bal) {

        this.name = name;

        this.bal = bal;
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is Encapsulation?
     * ------------------------------------------------------------------------
     *
     * Encapsulation means wrapping data and the methods that operate on
     * that data inside a class.
     *
     * The main purpose is to protect the internal state of an object.
     *
     * In this example:
     *
     * private String name;
     * private long bal;
     *
     * The data is hidden from direct outside access.
     *
     * Access is provided through methods:
     *
     * getName()
     * setName()
     * getBal()
     * setBal()
     *
     * The class therefore controls how its data is accessed or modified.
     *
     *
     * ------------------------------------------------------------------------
     * 2. Why Use Encapsulation?
     * ------------------------------------------------------------------------
     *
     * Without encapsulation:
     *
     * amit.bal = 1000000;
     *
     * Any external code could directly change the balance.
     *
     * This is dangerous for sensitive data.
     *
     * With encapsulation:
     *
     * private long bal;
     *
     * External code cannot directly modify it.
     *
     * Instead:
     *
     * amit.setBal(200, false);
     *
     * The class decides whether the operation is allowed.
     *
     *
     * Benefits:
     *
     * ✔ Data protection
     * ✔ Controlled access
     * ✔ Validation
     * ✔ Authorization
     * ✔ Maintainability
     * ✔ Better framework design
     *
     *
     * ------------------------------------------------------------------------
     * 3. Encapsulation Flow
     * ------------------------------------------------------------------------
     *
     * External Code
     *
     *       ↓
     *
     * Getter / Setter
     *
     *       ↓
     *
     * Validation / Business Rule
     *
     *       ↓
     *
     * Private Data
     *
     *
     * Example:
     *
     * amit.setBal(200, false);
     *
     *       ↓
     *
     * setBal()
     *
     *       ↓
     *
     * isCashier?
     *
     *       ↓
     *
     * false
     *
     *       ↓
     *
     * Update Rejected
     *
     *
     * ------------------------------------------------------------------------
     * 4. private Keyword
     * ------------------------------------------------------------------------
     *
     * private provides the highest level of normal Java member visibility.
     *
     * Example:
     *
     * private long bal;
     *
     * This means:
     *
     * bal can be accessed directly only inside ICICIBank.
     *
     * This prevents external classes from directly changing the value.
     *
     *
     * ------------------------------------------------------------------------
     * 5. Getter Method
     * ------------------------------------------------------------------------
     *
     * Example:
     *
     * public long getBal() {
     *     return bal;
     * }
     *
     * Breakdown:
     *
     * public
     *     ↓
     * Allows external classes to call the method.
     *
     * long
     *     ↓
     * Return type.
     *
     * getBal()
     *     ↓
     * Getter method.
     *
     * return bal
     *     ↓
     * Returns the private balance.
     *
     *
     * The caller can read the data without directly accessing the field.
     *
     *
     * ------------------------------------------------------------------------
     * 6. Setter Method with Business Logic
     * ------------------------------------------------------------------------
     *
     * Example:
     *
     * public void setBal(long bal, boolean isCashier) {
     *
     *     if(isCashier) {
     *         this.bal = bal;
     *     } else {
     *         System.out.println("Not allowed to modify the balance");
     *     }
     * }
     *
     *
     * This is important.
     *
     * A setter does not always have to blindly assign a value.
     *
     * It can perform:
     *
     * ✔ Validation
     * ✔ Authorization
     * ✔ Business rules
     * ✔ Logging
     * ✔ Auditing
     *
     *
     * ------------------------------------------------------------------------
     * 7. Understanding this.bal = bal
     * ------------------------------------------------------------------------
     *
     * this.bal = bal;
     *
     * Left side:
     *
     * this.bal
     *     ↓
     * Current object's instance variable.
     *
     * Right side:
     *
     * bal
     *     ↓
     * Method parameter.
     *
     * Therefore:
     *
     * Current object's balance = supplied balance.
     *
     *
     * ------------------------------------------------------------------------
     * 8. Real-Time SDET Framework Usage
     * ------------------------------------------------------------------------
     *
     * Encapsulation is extremely important in automation frameworks.
     *
     * Framework classes should hide internal implementation details and
     * expose only the operations that test developers actually need.
     *
     *
     * ------------------------------------------------------------------------
     * Example 1: DriverFactory
     * ------------------------------------------------------------------------
     *
     * public class DriverFactory {
     *
     *     private WebDriver driver;
     *
     *     public WebDriver getDriver() {
     *         return driver;
     *     }
     *
     *     public void initializeDriver(String browser) {
     *
     *         if(browser.equalsIgnoreCase("chrome")) {
     *             driver = new ChromeDriver();
     *         }
     *     }
     * }
     *
     *
     * Explanation:
     *
     * private WebDriver driver;
     *
     *       ↓
     *
     * Test classes cannot directly manipulate the internal driver field.
     *
     * initializeDriver()
     *
     *       ↓
     *
     * Controls how the driver is created.
     *
     * getDriver()
     *
     *       ↓
     *
     * Provides controlled access to the driver.
     *
     *
     * Benefits:
     *
     * ✔ Centralized driver management
     * ✔ Prevents accidental replacement
     * ✔ Easier maintenance
     * ✔ Cleaner test classes
     * ✔ Framework implementation is hidden
     *
     *
     * ------------------------------------------------------------------------
     * Example 2: ConfigReader
     * ------------------------------------------------------------------------
     *
     * public class ConfigReader {
     *
     *     private Properties prop;
     *
     *     public String getProperty(String key) {
     *         return prop.getProperty(key);
     *     }
     * }
     *
     *
     * Explanation:
     *
     * private Properties prop;
     *
     *       ↓
     *
     * Configuration storage is hidden.
     *
     * getProperty()
     *
     *       ↓
     *
     * Provides controlled read access.
     *
     * Test classes do not need to know how the properties file is loaded.
     *
     *
     * Benefits:
     *
     * ✔ Hides implementation details
     * ✔ Centralizes configuration access
     * ✔ Easier maintenance
     * ✔ Reduces duplicate code
     *
     *
     * ------------------------------------------------------------------------
     * Example 3: Page Object Model
     * ------------------------------------------------------------------------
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
     *         // locate elements
     *         // enter username
     *         // enter password
     *         // click login
     *     }
     * }
     *
     *
     * Explanation:
     *
     * private WebDriver driver;
     *
     *       ↓
     *
     * The page object hides the browser implementation.
     *
     * login()
     *
     *       ↓
     *
     * The test only calls the business operation.
     *
     * Test:
     *
     * LoginPage loginPage = new LoginPage(driver);
     * loginPage.login("admin", "password");
     *
     *
     * The test does not need to know:
     *
     * ✔ Locators
     * ✔ WebElement handling
     * ✔ Click implementation
     * ✔ Wait implementation
     *
     *
     * Benefits:
     *
     * ✔ Cleaner tests
     * ✔ Better maintainability
     * ✔ Reusable page operations
     * ✔ Reduced duplication
     * ✔ Encapsulation of UI implementation
     *
     *
     * ------------------------------------------------------------------------
     * Example 4: Test Data Object
     * ------------------------------------------------------------------------
     *
     * public class UserData {
     *
     *     private String username;
     *     private String password;
     *
     *     public String getUsername() {
     *         return username;
     *     }
     *
     *     public void setUsername(String username) {
     *         this.username = username;
     *     }
     * }
     *
     *
     * Explanation:
     *
     * Test data is stored inside the object.
     *
     * private fields
     *
     *       ↓
     *
     * Protect internal data.
     *
     * getters/setters
     *
     *       ↓
     *
     * Provide controlled access.
     *
     * This pattern is frequently used when reading:
     *
     * ✔ Excel data
     * ✔ JSON data
     * ✔ API payloads
     * ✔ Database records
     * ✔ Test configuration
     *
     *
     * ------------------------------------------------------------------------
     * 9. Real-Time Framework Benefits
     * ------------------------------------------------------------------------
     *
     * Encapsulation provides:
     *
     * ✔ Security
     *
     * Sensitive framework data can be hidden.
     *
     * ✔ Maintainability
     *
     * Internal implementation can change without changing test code.
     *
     * ✔ Reusability
     *
     * Common operations can be exposed through reusable methods.
     *
     * ✔ Validation
     *
     * Invalid values can be rejected before modifying state.
     *
     * ✔ Abstraction
     *
     * Users interact with operations instead of implementation details.
     *
     * ✔ Scalability
     *
     * Large automation frameworks become easier to maintain.
     *
     *
     * ------------------------------------------------------------------------
     * 10. Encapsulation vs Abstraction
     * ------------------------------------------------------------------------
     *
     * Encapsulation
     * -------------
     * Protects data and controls access.
     *
     * Example:
     *
     * private WebDriver driver;
     *
     *
     * Abstraction
     * -----------
     * Hides implementation complexity and exposes essential behavior.
     *
     * Example:
     *
     * loginPage.login(username, password);
     *
     *
     * Simple way to remember:
     *
     * Encapsulation
     *     ↓
     * How do we protect the data?
     *
     * Abstraction
     *     ↓
     * How do we hide the implementation?
     *
     *
     * ------------------------------------------------------------------------
     * 11. JVM / Memory Understanding
     * ------------------------------------------------------------------------
     *
     * When this executes:
     *
     * ICICIBank amit = new ICICIBank("Amit", 100);
     *
     * Flow:
     *
     * Class Loading
     *       ↓
     * new keyword
     *       ↓
     * Object created in Heap
     *       ↓
     * Constructor executes
     *       ↓
     * name and bal initialized
     *       ↓
     * Reference stored in 'amit'
     *
     *
     * When:
     *
     * amit.getBal();
     *
     * Stack frame is created for the method call.
     *
     * The reference points to the object in Heap.
     *
     * The method reads the object's private bal field.
     *
     *
     * ------------------------------------------------------------------------
     * 12. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What is Encapsulation?
     *
     * Answer:
     * Encapsulation is the process of wrapping data and methods together
     * and controlling access to the internal state of an object.
     *
     *
     * Q2. How do you achieve encapsulation in Java?
     *
     * Answer:
     * By declaring fields private and providing controlled access through
     * methods such as getters and setters.
     *
     *
     * Q3. Why should variables be private?
     *
     * Answer:
     * To prevent direct external modification and protect the object's state.
     *
     *
     * Q4. Is a setter always required for every private variable?
     *
     * Answer:
     * No.
     * A class should expose only the operations that are actually required.
     * This allows stronger control over the object's state.
     *
     *
     * Q5. Can a setter contain validation?
     *
     * Answer:
     * Yes.
     * A setter can validate input, enforce business rules, perform
     * authorization checks, or reject invalid values.
     *
     *
     * Q6. What is the difference between Encapsulation and Abstraction?
     *
     * Answer:
     * Encapsulation focuses on protecting data and controlling access,
     * while abstraction focuses on hiding implementation complexity.
     *
     *
     * Q7. Why is Encapsulation important in automation frameworks?
     *
     * Answer:
     * It hides framework implementation details and exposes controlled,
     * reusable operations to test classes.
     *
     *
     * Q8. Can a private variable be accessed outside the class?
     *
     * Answer:
     * Not directly.
     * It must be accessed through methods or other controlled mechanisms
     * provided by the class.
     *
     *
     * ------------------------------------------------------------------------
     * 13. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Keep instance variables private.
     *
     * ✔ Expose only required methods.
     *
     * ✔ Do not automatically create setters for every field.
     *
     * ✔ Validate data before modifying object state.
     *
     * ✔ Keep business rules inside the appropriate class.
     *
     * ✔ Hide framework implementation details.
     *
     * ✔ Prefer immutable fields when values should not change.
     *
     * ✔ Use meaningful getter and method names.
     *
     * ✔ Avoid exposing internal mutable objects directly.
     *
     * ✔ Keep Page Objects responsible for page behavior.
     *
     *
     * ------------------------------------------------------------------------
     * 14. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Getter:
     *
     * O(1)
     *
     * Setter:
     *
     * O(1)
     *
     * Since the example performs a fixed number of operations.
     *
     * Note:
     *
     * Encapsulation itself does not introduce a meaningful algorithmic
     * complexity. The complexity depends on what the getter/setter actually
     * performs.
     *
     * ========================================================================
     */
}