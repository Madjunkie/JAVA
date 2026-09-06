package javapractice.ex_23_OOPs_Super_Abstraction.abstraction;

/**
 * ============================================================================
 * Lab185_Abstract
 * ============================================================================
 * Concept:
 * Demonstrates the use of an Abstract Class and Abstract Method in Java.
 *
 * An abstract class is a class that cannot be directly instantiated.
 *
 * An abstract method is a method without a body.
 *
 * The child class must provide the implementation of the abstract method.
 *
 * An abstract class can contain both:
 *
 * ✔ Abstract methods    -> incomplete methods
 * ✔ Concrete methods    -> complete methods
 *
 * This allows a parent class to define WHAT a child must do,
 * while the child class defines HOW it will do it.
 * ============================================================================
 */

public class Lab185_Abstract {

    //==========================================================================
    // main()
    //
    // Purpose:
    // Demonstrates how an object of the child class can access:
    //
    // 1. The overridden abstract method.
    // 2. The inherited concrete method.
    //
    // Flow:
    //
    // Son Object Created
    //        ↓
    // Son Constructor
    //        ↓
    // loan50K() called
    //        ↓
    // Son's implementation executes
    //        ↓
    // load10K() called
    //        ↓
    // Father's concrete method executes
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Creating Son Object
        //
        // Son is a concrete class because it provides implementation
        // for Father's abstract method.
        //
        // new Son()
        //     ↓
        // Creates Son object in Heap
        //
        // s1
        //     ↓
        // Stores reference to the Son object
        //======================================================================

        Son s1 = new Son();


        //======================================================================
        // Calling Overridden Abstract Method
        //
        // Son provides the implementation of loan50K().
        //
        // Therefore:
        //
        // s1.loan50K()
        //       ↓
        // Son.loan50K()
        //======================================================================

        s1.loan50K();


        //======================================================================
        // Calling Inherited Concrete Method
        //
        // load10K() is already implemented in Father.
        //
        // Son inherits this method because it extends Father.
        //
        // Therefore:
        //
        // s1.load10K()
        //       ↓
        // Father.load10K()
        //======================================================================

        s1.load10K();
    }
}


/**
 * ============================================================================
 * Father
 * ============================================================================
 * Concept:
 * Abstract Parent Class.
 *
 * Father defines a common contract for its child classes.
 *
 * It contains:
 *
 * ✔ loan50K() -> Abstract method
 * ✔ load10K()  -> Concrete method
 *
 * This demonstrates that an abstract class can contain both
 * incomplete and complete methods.
 * ============================================================================
 */

abstract class Father {

    //==========================================================================
    // Abstract Method
    //
    // Purpose:
    // Defines a rule/contract that child classes must implement.
    //
    // There is no method body.
    //
    // Child classes are responsible for deciding HOW the operation works.
    //==========================================================================

    abstract void loan50K();


    //==========================================================================
    // Concrete Method
    //
    // Purpose:
    // Provides common implementation that can be directly inherited
    // by child classes.
    //
    // Unlike an abstract method, this method has a body.
    //==========================================================================

    void load10K() {

        System.out.println("Given!");
    }
}


/**
 * ============================================================================
 * Son
 * ============================================================================
 * Concept:
 * Concrete child class that extends the abstract Father class.
 *
 * Since Father contains the abstract method loan50K(),
 * Son must implement that method.
 * ============================================================================
 */

class Son extends Father {

    //==========================================================================
    // @Override
    //
    // Purpose:
    // Indicates that this method is implementing/overriding a method
    // declared in the parent class.
    //
    // Because loan50K() is abstract in Father,
    // Son provides the actual implementation.
    //==========================================================================

    @Override
    void loan50K() {

        System.out.println("Given by Son!");
    }
}


/*
 * ============================================================================
 *                      Senior SDET Concepts
 * ============================================================================
 *
 * 1. What is Abstraction?
 * ------------------------------------------------------------------------
 *
 * Abstraction means exposing the required behavior while hiding
 * unnecessary implementation details.
 *
 * In this example:
 *
 * Father says:
 *
 * "Every child must provide loan50K()."
 *
 * But Father does not tell the child HOW to provide the loan.
 *
 * Son decides the implementation.
 *
 *
 * Simple way to remember:
 *
 * WHAT
 *  ↓
 * Abstract Parent
 *
 * HOW
 *  ↓
 * Child Implementation
 *
 *
 * ------------------------------------------------------------------------
 * 2. What is an Abstract Class?
 * ------------------------------------------------------------------------
 *
 * A class declared using the abstract keyword is called an abstract class.
 *
 * Example:
 *
 * abstract class Father {
 *
 * }
 *
 * An abstract class cannot normally be instantiated directly.
 *
 * We cannot do:
 *
 * Father f = new Father();
 *
 * because Father is abstract.
 *
 *
 * But we can create an object of its concrete child:
 *
 * Son s1 = new Son();
 *
 *
 * ------------------------------------------------------------------------
 * 3. What is an Abstract Method?
 * ------------------------------------------------------------------------
 *
 * An abstract method is a method declared without a body.
 *
 * Example:
 *
 * abstract void loan50K();
 *
 *
 * Notice:
 *
 * There is no:
 *
 * {
 *     // implementation
 * }
 *
 *
 * The parent only defines the contract.
 *
 * The child provides the implementation.
 *
 *
 * ------------------------------------------------------------------------
 * 4. Abstract Method vs Concrete Method
 * ------------------------------------------------------------------------
 *
 * Abstract Method
 * ---------------
 *
 * abstract void loan50K();
 *
 * ✔ No method body
 * ✔ Defines a contract
 * ✔ Child must implement it
 *
 *
 * Concrete Method
 * ---------------
 *
 * void load10K() {
 *     System.out.println("Given!");
 * }
 *
 * ✔ Has method body
 * ✔ Contains implementation
 * ✔ Child can inherit it
 *
 *
 * Remember:
 *
 * Abstract
 *     ↓
 * WHAT should happen?
 *
 * Concrete
 *     ↓
 * HOW it happens?
 *
 *
 * ------------------------------------------------------------------------
 * 5. Why Use Abstraction?
 * ------------------------------------------------------------------------
 *
 * Imagine an automation framework supporting:
 *
 * Chrome
 * Firefox
 * Edge
 *
 * Every browser needs:
 *
 * openBrowser()
 *
 * But implementation may be different.
 *
 * Chrome:
 *
 * open Chrome
 *
 * Firefox:
 *
 * open Firefox
 *
 * Edge:
 *
 * open Edge
 *
 *
 * Instead of putting browser-specific logic in one large class,
 * we can define a common contract.
 *
 *
 * Browser
 *    ↓
 * Abstract Parent
 *    ↓
 * ┌──────────────┬──────────────┐
 * ↓              ↓              ↓
 * Chrome         Firefox        Edge
 *
 *
 * Each child implements the required behavior.
 *
 *
 * ------------------------------------------------------------------------
 * 6. Internal Working
 * ------------------------------------------------------------------------
 *
 * When this executes:
 *
 * Son s1 = new Son();
 *
 * Flow:
 *
 * new Son()
 *     ↓
 * JVM allocates object in Heap
 *     ↓
 * Son object is created
 *     ↓
 * Parent-child relationship exists
 *     ↓
 * s1 stores reference
 *
 *
 * Then:
 *
 * s1.loan50K();
 *
 *     ↓
 *
 * Son.loan50K()
 *
 *     ↓
 *
 * "Given by Son!"
 *
 *
 * And:
 *
 * s1.load10K();
 *
 *     ↓
 *
 * Father.load10K()
 *
 *     ↓
 *
 * "Given!"
 *
 *
 * ------------------------------------------------------------------------
 * 7. Important Point: Abstract Class Can Have Concrete Methods
 * ------------------------------------------------------------------------
 *
 * A common beginner mistake is thinking:
 *
 * "Abstract class can contain only abstract methods."
 *
 * That is NOT correct.
 *
 * An abstract class can contain:
 *
 * ✔ Abstract methods
 * ✔ Concrete methods
 * ✔ Variables
 * ✔ Constructors
 * ✔ Static methods
 * ✔ Other members
 *
 *
 * In this example:
 *
 * abstract class Father {
 *
 *     abstract void loan50K();
 *
 *     void load10K() {
 *         System.out.println("Given!");
 *     }
 * }
 *
 *
 * Father provides:
 *
 * Common behavior
 *       +
 * Required behavior
 *
 *
 * ------------------------------------------------------------------------
 * 8. Real-Time SDET Framework Usage
 * ------------------------------------------------------------------------
 *
 * Abstraction is very important in automation frameworks.
 *
 * Instead of allowing every test class to directly deal with
 * low-level implementation details, framework designers define
 * common contracts.
 *
 *
 * ------------------------------------------------------------------------
 * Example 1: Browser Abstraction
 * ------------------------------------------------------------------------
 *
 * abstract class Browser {
 *
 *     abstract void openBrowser();
 *
 *     void closeBrowser() {
 *         System.out.println("Browser Closed");
 *     }
 * }
 *
 *
 * class ChromeBrowser extends Browser {
 *
 *     @Override
 *     void openBrowser() {
 *         System.out.println("Chrome Started");
 *     }
 * }
 *
 *
 * class FirefoxBrowser extends Browser {
 *
 *     @Override
 *     void openBrowser() {
 *         System.out.println("Firefox Started");
 *     }
 * }
 *
 *
 * Explanation:
 *
 * Browser
 *     ↓
 * Defines common contract.
 *
 * openBrowser()
 *     ↓
 * Abstract method.
 *
 * Each browser must implement it.
 *
 * closeBrowser()
 *     ↓
 * Common implementation.
 *
 *
 * ChromeBrowser
 *     ↓
 * Implements Chrome-specific behavior.
 *
 * FirefoxBrowser
 *     ↓
 * Implements Firefox-specific behavior.
 *
 *
 * Benefits:
 *
 * ✔ Common contract
 * ✔ Less duplicate code
 * ✔ Easy to add new browsers
 * ✔ Better maintainability
 * ✔ Cleaner framework architecture
 *
 *
 * ------------------------------------------------------------------------
 * Example 2: Selenium WebDriver Abstraction
 * ------------------------------------------------------------------------
 *
 * In Selenium automation, we commonly write:
 *
 * WebDriver driver;
 *
 * driver = new ChromeDriver();
 *
 *
 * Here:
 *
 * WebDriver
 *     ↓
 * Common abstraction/interface
 *
 * ChromeDriver
 *     ↓
 * Concrete implementation
 *
 *
 * Test code can work with the common WebDriver type instead of
 * depending directly on every browser implementation.
 *
 *
 * Example:
 *
 * WebDriver driver = new ChromeDriver();
 *
 * driver.get("https://example.com");
 *
 *
 * Explanation:
 *
 * WebDriver driver
 *     ↓
 * Test code depends on the common contract.
 *
 * new ChromeDriver()
 *     ↓
 * Actual implementation is Chrome.
 *
 * driver.get()
 *     ↓
 * Selenium executes the browser-specific implementation.
 *
 *
 * Benefits:
 *
 * ✔ Browser independence
 * ✔ Easy browser switching
 * ✔ Loose coupling
 * ✔ Better maintainability
 * ✔ Supports cross-browser testing
 *
 *
 * ------------------------------------------------------------------------
 * Example 3: BasePage in Page Object Framework
 * ------------------------------------------------------------------------
 *
 * abstract class BasePage {
 *
 *     protected WebDriver driver;
 *
 *     public BasePage(WebDriver driver) {
 *         this.driver = driver;
 *     }
 *
 *     abstract void verifyPage();
 *
 *     void navigateBack() {
 *         driver.navigate().back();
 *     }
 * }
 *
 *
 * class LoginPage extends BasePage {
 *
 *     public LoginPage(WebDriver driver) {
 *         super(driver);
 *     }
 *
 *     @Override
 *     void verifyPage() {
 *         System.out.println("Login Page Verified");
 *     }
 * }
 *
 *
 * Explanation:
 *
 * BasePage
 *     ↓
 * Defines common page behavior.
 *
 * verifyPage()
 *     ↓
 * Each page must define its own verification.
 *
 * navigateBack()
 *     ↓
 * Common functionality reused by all pages.
 *
 * LoginPage
 *     ↓
 * Provides LoginPage-specific implementation.
 *
 *
 * Usage:
 *
 * LoginPage loginPage = new LoginPage(driver);
 *
 * loginPage.verifyPage();
 *
 *
 * Benefits:
 *
 * ✔ Reusable common functionality
 * ✔ Enforces page-level contracts
 * ✔ Reduces duplicate code
 * ✔ Easier maintenance
 * ✔ Supports scalable Page Object Model
 *
 *
 * ------------------------------------------------------------------------
 * Example 4: API Automation Abstraction
 * ------------------------------------------------------------------------
 *
 * abstract class APIClient {
 *
 *     abstract void sendRequest();
 *
 *     void logRequest() {
 *         System.out.println("Logging API Request");
 *     }
 * }
 *
 *
 * class UserAPIClient extends APIClient {
 *
 *     @Override
 *     void sendRequest() {
 *         System.out.println("Sending User API Request");
 *     }
 * }
 *
 *
 * Explanation:
 *
 * APIClient
 *     ↓
 * Defines common API behavior.
 *
 * sendRequest()
 *     ↓
 * Mandatory implementation.
 *
 * logRequest()
 *     ↓
 * Common behavior.
 *
 * UserAPIClient
 *     ↓
 * Provides user-specific implementation.
 *
 *
 * Benefits:
 *
 * ✔ Standard API structure
 * ✔ Reusable logging
 * ✔ Consistent framework design
 * ✔ Easier extension for new APIs
 *
 *
 * ------------------------------------------------------------------------
 * 9. Why Real Frameworks Use Abstraction
 * ------------------------------------------------------------------------
 *
 * Without abstraction:
 *
 * Test classes may directly depend on implementation classes.
 *
 * This creates tight coupling.
 *
 *
 * Example:
 *
 * ChromeDriver driver = new ChromeDriver();
 *
 *
 * If the entire framework depends directly on ChromeDriver,
 * switching to Firefox may require many code changes.
 *
 *
 * With abstraction:
 *
 * WebDriver driver = new ChromeDriver();
 *
 *
 * The test code depends on the common contract.
 *
 *
 * This supports:
 *
 * ✔ Loose Coupling
 * ✔ Maintainability
 * ✔ Extensibility
 * ✔ Cross-browser execution
 * ✔ Framework scalability
 *
 *
 * ------------------------------------------------------------------------
 * 10. Abstraction + Polymorphism
 * ------------------------------------------------------------------------
 *
 * Abstraction becomes especially powerful when combined with
 * polymorphism.
 *
 * Example:
 *
 * Browser browser = new ChromeBrowser();
 *
 * browser.openBrowser();
 *
 *
 * The reference type:
 *
 * Browser
 *
 * defines what operations are available.
 *
 * The actual object:
 *
 * ChromeBrowser
 *
 * determines which implementation executes.
 *
 *
 * Flow:
 *
 * Browser reference
 *        ↓
 * ChromeBrowser object
 *        ↓
 * openBrowser()
 *        ↓
 * Chrome implementation
 *
 *
 * This is a very important concept for Senior SDET interviews.
 *
 *
 * ------------------------------------------------------------------------
 * 11. JVM / Memory Concepts
 * ------------------------------------------------------------------------
 *
 * For:
 *
 * Son s1 = new Son();
 *
 * Reference variable:
 *
 * s1
 *
 * is associated with the current method's stack frame.
 *
 *
 * The actual Son object is created in the Heap.
 *
 *
 * Conceptually:
 *
 * Stack
 * ┌─────────────────────┐
 * │ s1                  │
 * │ reference           │
 * └──────────┬──────────┘
 *            │
 *            ↓
 * Heap
 * ┌─────────────────────┐
 * │ Son Object          │
 * │                     │
 * │ inherited Father    │
 * │ members + Son       │
 * │ behavior             │
 * └─────────────────────┘
 *
 *
 * The abstract Father class itself is not instantiated here.
 *
 *
 * ------------------------------------------------------------------------
 * 12. Important Rules of Abstract Classes
 * ------------------------------------------------------------------------
 *
 * ✔ Abstract classes cannot normally be instantiated directly.
 *
 * ✔ Abstract classes can contain abstract methods.
 *
 * ✔ Abstract classes can contain concrete methods.
 *
 * ✔ Child classes must implement inherited abstract methods unless
 *   the child is also abstract.
 *
 * ✔ Abstract methods cannot have a method body.
 *
 * ✔ An abstract class can have constructors.
 *
 * ✔ Abstract classes can have instance variables.
 *
 *
 * ------------------------------------------------------------------------
 * 13. Interview Questions
 * ------------------------------------------------------------------------
 *
 * Q1. What is abstraction?
 *
 * Answer:
 * Abstraction is the process of exposing essential behavior while
 * hiding implementation details.
 *
 *
 * Q2. What is an abstract class?
 *
 * Answer:
 * A class declared using the abstract keyword that may contain
 * abstract and concrete methods.
 *
 *
 * Q3. Can we create an object of an abstract class?
 *
 * Answer:
 * No, we cannot directly instantiate an abstract class.
 *
 *
 * Q4. Can an abstract class have concrete methods?
 *
 * Answer:
 * Yes.
 *
 *
 * Q5. What happens if a child class does not implement an abstract method?
 *
 * Answer:
 * The child class must also be declared abstract.
 *
 *
 * Q6. Can an abstract class have a constructor?
 *
 * Answer:
 * Yes.
 *
 *
 * Q7. Why is abstraction useful in Selenium?
 *
 * Answer:
 * It allows framework code to depend on common contracts rather than
 * concrete browser implementations, improving loose coupling and
 * maintainability.
 *
 *
 * Q8. What is the difference between abstraction and encapsulation?
 *
 * Answer:
 *
 * Abstraction
 *     ↓
 * Hides implementation complexity.
 *
 * Encapsulation
 *     ↓
 * Protects data and controls access.
 *
 *
 * Q9. Can an abstract method be private?
 *
 * Answer:
 * No.
 * A private method cannot be overridden by a child class, so a private
 * method cannot be abstract.
 *
 *
 * Q10. Can an abstract class contain only concrete methods?
 *
 * Answer:
 * Yes.
 * A class can be abstract even without having an abstract method.
 * This can be useful when the designer wants to prevent direct
 * instantiation of the class.
 *
 *
 * ------------------------------------------------------------------------
 * 14. Best Practices
 * ------------------------------------------------------------------------
 *
 * ✔ Use abstraction when multiple implementations share a common contract.
 *
 * ✔ Keep common functionality in the abstract parent.
 *
 * ✔ Put implementation-specific behavior in child classes.
 *
 * ✔ Avoid putting too much business logic into abstract base classes.
 *
 * ✔ Prefer composition when inheritance does not represent a true
 *   "is-a" relationship.
 *
 * ✔ Keep abstract methods focused and meaningful.
 *
 * ✔ Use meaningful names for abstract classes and methods.
 *
 * ✔ Combine abstraction with polymorphism when designing scalable
 *   automation frameworks.
 *
 *
 * ------------------------------------------------------------------------
 * 15. Time Complexity
 * ------------------------------------------------------------------------
 *
 * Abstraction itself does not have an algorithmic time complexity.
 *
 * Method execution complexity depends on the implementation.
 *
 * Example:
 *
 * loan50K()
 *
 * performs a simple print operation.
 *
 * Therefore, for this example, the operation is effectively:
 *
 * O(1)
 *
 *
 * The important benefit of abstraction is not performance.
 *
 * Its primary benefits are:
 *
 * ✔ Maintainability
 * ✔ Loose coupling
 * ✔ Reusability
 * ✔ Extensibility
 * ✔ Framework scalability
 *
 * ========================================================================
 */