package javapractice.ex_23_OOPs_Super_Abstraction.abstraction;

/**
 * ============================================================================
 * Lab186_Better_Abstract_Class
 * ============================================================================
 *
 * Concept:
 * Demonstrates a practical use of an Abstract Class.
 *
 * This example covers:
 *
 * - Abstract class
 * - Abstract methods
 * - Inheritance
 * - Method overriding
 * - Concrete child class
 * - Runtime method execution
 * - Abstraction
 * - "What" vs "How"
 * - Real-world framework design
 *
 *
 * Main idea:
 *
 * The abstract Car1 class defines WHAT every car must do:
 *
 *      startCar()
 *      stopCar()
 *
 * The Alto class defines HOW those operations are performed.
 *
 *
 * This is the main purpose of abstraction:
 *
 *      WHAT
 *       ↓
 * Abstract class
 *       ↓
 *      HOW
 *       ↓
 * Concrete child class
 *
 *
 * Senior SDET relevance:
 *
 * The same design is used in automation frameworks:
 *
 *      BasePage
 *          ↓
 *      LoginPage
 *
 *      BaseTest
 *          ↓
 *      LoginTest
 *
 *      BaseApiClient
 *          ↓
 *      UserApiClient
 *
 * ============================================================================
 */
public class Lab186_Better_Abstract_Class {

    //======================================================================
    // main()
    //======================================================================

    /**
     * ======================================================================
     * main()
     * ======================================================================
     *
     * Purpose:
     * Entry point of the Java program.
     *
     * Action:
     * Creates an Alto object and calls its drive() method.
     *
     * Concept:
     * Demonstrates object creation and method execution.
     * ======================================================================
     */
    public static void main(String[] args) {

        //==================================================================
        // STEP 1 - Create Alto Object
        //==================================================================

        /*
         * new Alto()
         *
         * ↓
         * Creates an Alto object.
         *
         * ↓
         * Constructor executes.
         *
         * ↓
         * Object is created in Heap memory.
         *
         * ↓
         * Reference is stored in the variable "car".
         */
        Alto car = new Alto();


        //==================================================================
        // STEP 2 - Call drive()
        //==================================================================

        /*
         * car.drive()
         *
         * ↓
         * Calls drive() method of Alto.
         *
         * ↓
         * drive() calls startCar()
         *
         * ↓
         * Car starts.
         *
         * ↓
         * Driving message is printed.
         *
         * ↓
         * drive() calls stopCar()
         *
         * ↓
         * Car stops.
         */
        car.drive();
    }
}


/**
 * ============================================================================
 * Alto
 * ============================================================================
 *
 * Alto is a concrete class.
 *
 * It extends the abstract Car1 class.
 *
 *
 * Relationship:
 *
 * Alto
 *   ↓
 * extends
 *   ↓
 * Car1
 *
 *
 * Because Car1 contains abstract methods:
 *
 *      startCar()
 *      stopCar()
 *
 * Alto MUST provide implementations for both methods.
 *
 * ============================================================================
 */
class Alto extends Car1 {


    //======================================================================
    // drive()
    //======================================================================

    /**
     * ======================================================================
     * drive()
     * ======================================================================
     *
     * Purpose:
     * Represents the complete driving operation of the Alto.
     *
     * Action:
     *
     * 1. Starts the car.
     * 2. Drives the car.
     * 3. Stops the car.
     *
     * Concept:
     * Demonstrates how a concrete class can use abstract methods that
     * are implemented by the child class.
     * ======================================================================
     */
    void drive() {

        //==================================================================
        // STEP 1 - Start Car
        //==================================================================

        /*
         * startCar()
         *
         * ↓
         * Calls the implementation provided by Alto.
         */
        startCar();


        //==================================================================
        // STEP 2 - Drive
        //==================================================================

        /*
         * This is the actual business operation.
         */
        System.out.println("We are driving a Car");


        //==================================================================
        // STEP 3 - Stop Car
        //==================================================================

        /*
         * stopCar()
         *
         * ↓
         * Calls the implementation provided by Alto.
         */
        stopCar();
    }


    //======================================================================
    // startCar()
    //======================================================================

    /**
     * ======================================================================
     * startCar()
     * ======================================================================
     *
     * Purpose:
     * Provides the Alto-specific implementation of startCar().
     *
     * Action:
     * Prints the message that the Alto is starting.
     *
     * Concept:
     * Demonstrates method overriding.
     *
     * Parent declaration:
     *
     * abstract void startCar();
     *
     * Child implementation:
     *
     * void startCar() {
     *     ...
     * }
     * ======================================================================
     */
    @Override
    void startCar() {

        System.out.println("Starting a car alto");
    }


    //======================================================================
    // stopCar()
    //======================================================================

    /**
     * ======================================================================
     * stopCar()
     * ======================================================================
     *
     * Purpose:
     * Provides the Alto-specific implementation of stopCar().
     *
     * Action:
     * Prints the message that the Alto is stopping.
     *
     * Concept:
     * Demonstrates method overriding of an abstract method.
     * ======================================================================
     */
    @Override
    void stopCar() {

        System.out.println("Stopping a car alto");
    }
}


/**
 * ============================================================================
 * Car1
 * ============================================================================
 *
 * Car1 is an ABSTRACT CLASS.
 *
 * It defines a contract for all child car classes.
 *
 *
 * It says:
 *
 * Every concrete car MUST know:
 *
 *      1. How to start
 *      2. How to stop
 *
 *
 * But Car1 does NOT decide HOW the individual car performs these operations.
 *
 *
 * Therefore:
 *
 * Car1 defines:
 *
 *      WHAT
 *
 * Alto defines:
 *
 *      HOW
 *
 * ============================================================================
 */
abstract class Car1 {


    //======================================================================
    // startCar()
    //======================================================================

    /**
     * ======================================================================
     * startCar()
     * ======================================================================
     *
     * Purpose:
     * Defines a mandatory operation for every concrete car.
     *
     * Action:
     * No implementation is provided here.
     *
     * Concept:
     * Abstract method.
     *
     * The child class must provide the implementation.
     * ======================================================================
     */
    abstract void startCar();


    //======================================================================
    // stopCar()
    //======================================================================

    /**
     * ======================================================================
     * stopCar()
     * ======================================================================
     *
     * Purpose:
     * Defines a mandatory operation for every concrete car.
     *
     * Action:
     * No implementation is provided here.
     *
     * Concept:
     * Abstract method.
     *
     * The child class must provide the implementation.
     * ======================================================================
     */
    abstract void stopCar();
}


/*
 * ============================================================================
 * 1. WHAT IS ABSTRACTION?
 * ============================================================================
 *
 * Abstraction means:
 *
 *      Hide implementation details
 *      +
 *      Expose required behavior
 *
 *
 * Simple example:
 *
 * When you drive a car:
 *
 * You know:
 *
 *      start
 *      drive
 *      stop
 *
 *
 * You don't need to know:
 *
 *      How the engine creates combustion
 *      How fuel injection works
 *      How the transmission works
 *      How the braking system internally works
 *
 *
 * You use the behavior without worrying about its internal implementation.
 *
 *
 * That is abstraction.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 2. WHAT PROBLEM DOES ABSTRACTION SOLVE?
 * ============================================================================
 *
 * Imagine we have multiple cars:
 *
 *
 *              Car1
 *                |
 *       +--------+--------+
 *       |        |        |
 *       ↓        ↓        ↓
 *     Alto    BMW      Tesla
 *
 *
 * Every car must:
 *
 *      startCar()
 *      stopCar()
 *
 *
 * But each car may implement those operations differently.
 *
 *
 * Car1 says:
 *
 *      "Every car MUST provide these operations."
 *
 *
 * Alto says:
 *
 *      "This is HOW Alto starts."
 *
 *
 * BMW says:
 *
 *      "This is HOW BMW starts."
 *
 *
 * Tesla says:
 *
 *      "This is HOW Tesla starts."
 *
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 3. WHAT DOES abstract MEAN?
 * ============================================================================
 *
 * When we write:
 *
 *      abstract class Car1
 *
 * we are saying:
 *
 *      Car1 is an incomplete/base design.
 *
 *
 * It is intended to be extended by child classes.
 *
 *
 * Therefore this is NOT allowed:
 *
 *      Car1 car = new Car1();
 *
 * ❌ Compile-time error.
 *
 *
 * Why?
 *
 * Because Car1 contains abstract methods that don't have implementations.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 4. ABSTRACT METHOD
 * ============================================================================
 *
 * Example:
 *
 *      abstract void startCar();
 *
 *
 * Breakdown:
 *
 * abstract
 *      ↓
 * Method has no implementation here.
 *
 *
 * void
 *      ↓
 * Method returns nothing.
 *
 *
 * startCar
 *      ↓
 * Method name.
 *
 *
 * ()
 *      ↓
 * No parameters.
 *
 *
 * ;
 *      ↓
 * No method body is provided.
 *
 *
 * The child class must provide the implementation.
 *
 *
 * Parent:
 *
 *      abstract void startCar();
 *
 *
 * Child:
 *
 *      @Override
 *      void startCar() {
 *          System.out.println("Starting a car alto");
 *      }
 *
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 5. CONCRETE CLASS
 * ============================================================================
 *
 * A concrete class is a normal class that provides implementations for
 * required abstract methods.
 *
 *
 * Example:
 *
 *      class Alto extends Car1
 *
 *
 * Alto implements:
 *
 *      startCar()
 *      stopCar()
 *
 *
 * Therefore:
 *
 *      Alto can be instantiated.
 *
 *
 *      Alto car = new Alto();
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 6. METHOD OVERRIDING
 * ============================================================================
 *
 * Parent:
 *
 *      abstract void startCar();
 *
 *
 * Child:
 *
 *      @Override
 *      void startCar() {
 *          System.out.println("Starting a car alto");
 *      }
 *
 *
 * The child provides a specific implementation.
 *
 *
 * Execution:
 *
 *      Car1
 *       ↓
 *      startCar() declared
 *       ↓
 *      Alto
 *       ↓
 *      startCar() implemented
 *
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 7. WHAT vs HOW
 * ============================================================================
 *
 *
 * This is one of the most important ideas in abstraction.
 *
 *
 * Car1:
 *
 *      WHAT should happen?
 *
 *      startCar()
 *      stopCar()
 *
 *
 * Alto:
 *
 *      HOW should it happen?
 *
 *      System.out.println("Starting a car alto");
 *      System.out.println("Stopping a car alto");
 *
 *
 *
 * Therefore:
 *
 *      ABSTRACT CLASS
 *             ↓
 *           WHAT
 *
 *             ↓
 *
 *      CONCRETE CLASS
 *             ↓
 *           HOW
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 8. EXECUTION FLOW
 * ============================================================================
 *
 *
 * main()
 *   ↓
 * new Alto()
 *   ↓
 * Alto object created
 *   ↓
 * car.drive()
 *   ↓
 * Alto.drive()
 *   ↓
 * startCar()
 *   ↓
 * Alto.startCar()
 *   ↓
 * "Starting a car alto"
 *   ↓
 * "We are driving a Car"
 *   ↓
 * stopCar()
 *   ↓
 * Alto.stopCar()
 *   ↓
 * "Stopping a car alto"
 *
 *
 * Final output:
 *
 *      Starting a car alto
 *      We are driving a Car
 *      Stopping a car alto
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 9. IMPORTANT DESIGN OBSERVATION
 * ============================================================================
 *
 * Notice that Car1 does NOT have:
 *
 *      drive()
 *
 *
 * Why?
 *
 * Because in this design the common contract is:
 *
 *      start
 *      stop
 *
 *
 * The Alto class decides the complete driving sequence:
 *
 *      start
 *      drive
 *      stop
 *
 *
 * This is an example of deciding what belongs in the abstraction and what
 * belongs in the concrete implementation.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 10. REAL-TIME SELENIUM FRAMEWORK USAGE
 * ============================================================================
 *
 * This same concept can be used with a BasePage.
 *
 *
 * Example:
 *
 *
 * public abstract class BasePage {
 *
 *     protected WebDriver driver;
 *
 *     public BasePage(WebDriver driver) {
 *         this.driver = driver;
 *     }
 *
 *     public abstract boolean isPageLoaded();
 *
 *
 *     public void click(By locator) {
 *         driver.findElement(locator).click();
 *     }
 * }
 *
 *
 * LoginPage:
 *
 *
 * public class LoginPage extends BasePage {
 *
 *     public LoginPage(WebDriver driver) {
 *         super(driver);
 *     }
 *
 *
 *     @Override
 *     public boolean isPageLoaded() {
 *
 *         return driver.getTitle().contains("Login");
 *     }
 * }
 *
 *
 * ============================================================================
 * WHAT IS HAPPENING?
 * ============================================================================
 *
 *
 * BasePage says:
 *
 *      Every page must provide:
 *
 *      isPageLoaded()
 *
 *
 * But BasePage doesn't know how every page verifies itself.
 *
 *
 * LoginPage says:
 *
 *      I know how LoginPage is verified.
 *
 *
 * This is abstraction.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 11. REAL-TIME FRAMEWORK FLOW
 * ============================================================================
 *
 *
 *                 BasePage
 *                    |
 *                    |
 *          abstract isPageLoaded()
 *                    |
 *          +---------+---------+
 *          |                   |
 *          ↓                   ↓
 *      LoginPage          CheckoutPage
 *          |                   |
 *          ↓                   ↓
 *      Login-specific      Checkout-specific
 *      implementation      implementation
 *
 *
 * BasePage defines WHAT.
 *
 * Child page defines HOW.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 12. DRIVER ABSTRACTION
 * ============================================================================
 *
 * Abstraction can also be used for browser handling.
 *
 *
 * Example:
 *
 *
 * public abstract class Browser {
 *
 *     public abstract void launch();
 *
 *     public abstract void close();
 * }
 *
 *
 * ChromeBrowser:
 *
 *
 * public class ChromeBrowser extends Browser {
 *
 *     @Override
 *     public void launch() {
 *         // Chrome implementation
 *     }
 *
 *     @Override
 *     public void close() {
 *         // Chrome close implementation
 *     }
 * }
 *
 *
 * FirefoxBrowser:
 *
 *
 * public class FirefoxBrowser extends Browser {
 *
 *     @Override
 *     public void launch() {
 *         // Firefox implementation
 *     }
 *
 *     @Override
 *     public void close() {
 *         // Firefox close implementation
 *     }
 * }
 *
 *
 * This becomes useful when designing framework components that support
 * multiple implementations.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 13. API AUTOMATION EXAMPLE
 * ============================================================================
 *
 * Imagine:
 *
 *
 * public abstract class BaseApiClient {
 *
 *     protected String baseUrl;
 *
 *     public BaseApiClient(String baseUrl) {
 *         this.baseUrl = baseUrl;
 *     }
 *
 *     public abstract Response executeRequest();
 * }
 *
 *
 * Then:
 *
 *
 * public class UserApiClient extends BaseApiClient {
 *
 *     @Override
 *     public Response executeRequest() {
 *
 *         // User API implementation
 *
 *         return null;
 *     }
 * }
 *
 *
 * BaseApiClient:
 *
 *      WHAT?
 *
 *      executeRequest()
 *
 *
 * UserApiClient:
 *
 *      HOW?
 *
 *      Actual user API implementation.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 14. PLAYWRIGHT EXAMPLE
 * ============================================================================
 *
 * The same concept can be used with Playwright.
 *
 *
 * public abstract class BasePage {
 *
 *     protected Page page;
 *
 *     public BasePage(Page page) {
 *         this.page = page;
 *     }
 *
 *     public abstract boolean isPageLoaded();
 * }
 *
 *
 * LoginPage:
 *
 *
 * public class LoginPage extends BasePage {
 *
 *     public LoginPage(Page page) {
 *         super(page);
 *     }
 *
 *     @Override
 *     public boolean isPageLoaded() {
 *
 *         return page.title().contains("Login");
 *     }
 * }
 *
 *
 * Again:
 *
 *      BasePage
 *         ↓
 *        WHAT
 *
 *         ↓
 *
 *      LoginPage
 *         ↓
 *        HOW
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 15. ABSTRACTION + ENCAPSULATION
 * ============================================================================
 *
 * These two OOP concepts are often used together.
 *
 *
 * ENCAPSULATION:
 *
 *      Protect internal data.
 *
 *      Example:
 *
 *      private By username;
 *
 *
 * ABSTRACTION:
 *
 *      Hide implementation complexity.
 *
 *      Example:
 *
 *      login();
 *
 *
 *
 * Easy way to remember:
 *
 *
 * Encapsulation:
 *
 *      "Don't directly touch my internal data."
 *
 *
 * Abstraction:
 *
 *      "You don't need to know how I do it."
 *
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 16. JVM / MEMORY CONCEPT
 * ============================================================================
 *
 * When we execute:
 *
 *      Alto car = new Alto();
 *
 *
 * Conceptually:
 *
 *
 * Stack
 * +--------------------+
 * | car                |
 * |   |                |
 * +---|----------------+
 *     |
 *     | reference
 *     ↓
 *
 * Heap
 * +--------------------+
 * | Alto Object        |
 * +--------------------+
 *
 *
 * When:
 *
 *      car.drive();
 *
 *
 * The JVM executes the method associated with the actual Alto object.
 *
 *
 * Flow:
 *
 *      car
 *       ↓
 *      Alto object
 *       ↓
 *      drive()
 *       ↓
 *      startCar()
 *       ↓
 *      Alto.startCar()
 *       ↓
 *      stopCar()
 *       ↓
 *      Alto.stopCar()
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 17. SENIOR SDET BENEFITS
 * ============================================================================
 *
 * Abstraction provides:
 *
 * 1. Reusability
 *
 * Common behavior can be centralized.
 *
 *
 * 2. Maintainability
 *
 * Changes to common framework behavior can be made in one place.
 *
 *
 * 3. Loose Coupling
 *
 * Test code does not need to know low-level implementation details.
 *
 *
 * 4. Scalability
 *
 * New implementations can be added without redesigning the entire framework.
 *
 *
 * 5. Consistency
 *
 * All child classes follow the same contract.
 *
 *
 * 6. Better Framework Architecture
 *
 * It creates clear boundaries between framework layers.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 18. COMMON BEGINNER MISTAKES
 * ============================================================================
 *
 *
 * Mistake 1:
 *
 * Trying to create an object of an abstract class.
 *
 *
 *      Car1 car = new Car1();
 *
 * ❌ Not allowed.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Mistake 2:
 *
 * Forgetting to implement abstract methods.
 *
 *
 *      class Alto extends Car1 {
 *
 *      }
 *
 *
 * ❌ Alto must implement startCar() and stopCar(), or Alto itself must
 * be abstract.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Mistake 3:
 *
 * Thinking an abstract class can contain only abstract methods.
 *
 *
 * Wrong.
 *
 *
 * An abstract class can contain:
 *
 * - Abstract methods
 * - Concrete methods
 * - Variables
 * - Constructors
 * - Static methods
 * - Other members
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Mistake 4:
 *
 * Confusing abstraction with encapsulation.
 *
 *
 * Encapsulation:
 *
 *      Protect internal state.
 *
 *
 * Abstraction:
 *
 *      Hide implementation complexity.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 19. INTERVIEW QUESTIONS
 * ============================================================================
 *
 *
 * Q1. What is abstraction?
 *
 * Answer:
 *
 * Abstraction is an OOP principle that hides implementation details and
 * exposes only the required behavior.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q2. How can abstraction be achieved in Java?
 *
 * Answer:
 *
 * Primarily through abstract classes and interfaces.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q3. Can we instantiate an abstract class?
 *
 * Answer:
 *
 * No. An abstract class cannot be directly instantiated.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q4. Can an abstract class contain concrete methods?
 *
 * Answer:
 *
 * Yes. An abstract class can contain both abstract and concrete methods.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q5. Does an abstract class have to contain an abstract method?
 *
 * Answer:
 *
 * No. Java allows an abstract class without abstract methods.
 *
 * However, the class is still abstract and cannot be directly instantiated.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q6. What happens if a child class doesn't implement an abstract method?
 *
 * Answer:
 *
 * The child class must either implement the method or itself be declared
 * abstract.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q7. Why do we use @Override?
 *
 * Answer:
 *
 * It indicates that a method is intended to override a parent-class or
 * interface method and allows the compiler to detect signature mistakes.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q8. What is the difference between an abstract class and a concrete class?
 *
 * Answer:
 *
 * An abstract class cannot be directly instantiated and may contain
 * incomplete behavior. A concrete class can be instantiated and provides
 * implementations for required abstract methods.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q9. How can abstraction help Selenium framework design?
 *
 * Answer:
 *
 * It allows common framework behavior and contracts to be defined in
 * classes such as BasePage, while individual pages provide their specific
 * implementations.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * Q10. What is the difference between abstraction and encapsulation?
 *
 * Answer:
 *
 * Encapsulation controls access to internal state, while abstraction hides
 * implementation complexity and exposes required behavior.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 20. TIME COMPLEXITY
 * ============================================================================
 *
 * Time Complexity is not directly applicable to abstraction itself.
 *
 * Abstraction is an object-oriented design concept rather than an algorithm.
 *
 *
 * However, individual methods implemented inside an abstraction can have
 * their own time and space complexity.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 21. SENIOR SDET MENTAL MODEL
 * ============================================================================
 *
 *
 *                     ABSTRACTION
 *                          |
 *                          ↓
 *                         WHAT
 *                          |
 *                          ↓
 *                  Abstract Class
 *                          |
 *             +------------+------------+
 *             |                         |
 *             ↓                         ↓
 *      Abstract Methods          Common Behavior
 *             |
 *             ↓
 *        Concrete Class
 *             |
 *             ↓
 *             HOW
 *             |
 *             ↓
 *        Actual Implementation
 *
 *
 *
 * Real automation:
 *
 *
 *                    BasePage
 *                       |
 *                       ↓
 *              Defines common contract
 *                       |
 *             +---------+---------+
 *             |                   |
 *             ↓                   ↓
 *         LoginPage         CheckoutPage
 *             |                   |
 *             ↓                   ↓
 *       Specific logic       Specific logic
 *
 *
 * ============================================================================
 *
 * The most important sentence to remember:
 *
 *
 *      ABSTRACT CLASS
 *              ↓
 *             WHAT
 *
 *      CONCRETE CLASS
 *              ↓
 *             HOW
 *
 *
 * This is the core idea behind abstraction.
 *
 * ============================================================================
 */