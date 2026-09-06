package javapractice.ex_20_OOPs_Polymorphism.methodoverloading;

/**
 * ============================================================================
 * Lab188_REAL_MOverloading
 * ============================================================================
 * Concept:
 * Demonstrates Method Overloading using a real-time Web Automation example.
 *
 * Method Overloading means defining multiple methods with:
 *
 * ✔ Same method name
 * ✔ Different parameter lists
 *
 * Java decides which overloaded method to execute at COMPILE TIME based on
 * the arguments passed to the method.
 *
 * This example demonstrates:
 *
 * 1. Method Overloading
 * 2. Compile-Time Polymorphism
 * 3. Default browser execution
 * 4. Browser-specific execution
 * 5. Real-time Automation Framework usage
 * ============================================================================
 */

public class Lab188_REAL_MOverloading {

    //==========================================================================
    // main()
    //==========================================================================
    //
    // Purpose:
    // Demonstrates how overloaded methods can be called with different
    // arguments.
    //
    // Action:
    // 1. Creates WebAutomation object.
    // 2. Calls openBrowser() without arguments.
    // 3. Calls openBrowser() with browser name.
    //
    // Concept:
    // The compiler determines which openBrowser() method should be called
    // based on the arguments passed.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Creating WebAutomation Object
        //======================================================================
        //
        // WebAutomation
        //      ↓
        // Class / Reference Type
        //
        // new WebAutomation()
        //      ↓
        // Creates object in Heap
        //
        // t1
        //      ↓
        // Stores reference to the object
        //======================================================================

        WebAutomation t1 = new WebAutomation();


        //======================================================================
        // Calling openBrowser() - No Parameters
        //======================================================================
        //
        // Method call:
        //
        // t1.openBrowser();
        //
        // Arguments passed:
        // ZERO
        //
        // Therefore Java selects:
        //
        // openBrowser()
        //
        // This is determined at compile time.
        //======================================================================

        t1.openBrowser();


        //======================================================================
        // Calling openBrowser() - One String Parameter
        //======================================================================
        //
        // Method call:
        //
        // t1.openBrowser("firefox");
        //
        // Argument:
        //
        // String
        //
        // Therefore Java selects:
        //
        // openBrowser(String browser)
        //
        // The browser name is passed to the method.
        //======================================================================

        t1.openBrowser("firefox");
    }
}


/**
 * ============================================================================
 * WebAutomation
 * ============================================================================
 *
 * Purpose:
 * Represents a simplified Web Automation component.
 *
 * Concept:
 * This class demonstrates how method overloading can provide multiple ways
 * to start a browser.
 *
 * The caller can either:
 *
 * 1. Start the default browser.
 *
 * OR
 *
 * 2. Explicitly specify the browser.
 * ============================================================================
 */
class WebAutomation {

    //==========================================================================
    // openBrowser()
    //==========================================================================
    //
    // Purpose:
    // Starts the default browser.
    //
    // Parameters:
    // None
    //
    // Concept:
    // This is the first overloaded version of openBrowser().
    //==========================================================================

    void openBrowser() {

        System.out.println("Default browser!!");
    }


    //==========================================================================
    // openBrowser(String browser)
    //==========================================================================
    //
    // Purpose:
    // Starts a specific browser requested by the caller.
    //
    // Parameter:
    // browser -> Browser name provided by the caller.
    //
    // Concept:
    // This is the second overloaded version of openBrowser().
    //
    // Same method name:
    //
    // openBrowser
    //
    // Different parameter list:
    //
    // String browser
    //
    // Therefore Java treats it as a different overloaded method.
    //==========================================================================

    void openBrowser(String browser) {

        System.out.println("Starting browser!! " + browser);
    }
}


/*
 * ============================================================================
 *                      Senior SDET Concepts
 * ============================================================================
 *
 * 1. What is Method Overloading?
 * ----------------------------------------------------------------------------
 *
 * Method Overloading means defining multiple methods with the same method
 * name but different parameter lists within the same class.
 *
 *
 * In this example:
 *
 * openBrowser()
 *
 * and
 *
 * openBrowser(String browser)
 *
 *
 * Both methods have the same name:
 *
 * openBrowser
 *
 * But their parameters are different.
 *
 *
 * Therefore they are overloaded methods.
 *
 *
 * ============================================================================
 *
 * 2. Why Do We Need Method Overloading?
 * ----------------------------------------------------------------------------
 *
 * Imagine an automation framework where a browser can be started in
 * different ways.
 *
 * We may want:
 *
 * openBrowser()
 *
 * to start the default browser.
 *
 *
 * Or:
 *
 * openBrowser("firefox")
 *
 * to start a specific browser.
 *
 *
 * Without method overloading, we might create different method names:
 *
 * startDefaultBrowser()
 *
 * startBrowserWithName()
 *
 *
 * This can make the API less consistent.
 *
 *
 * With method overloading:
 *
 * openBrowser()
 *
 * openBrowser("firefox")
 *
 *
 * The method name remains meaningful and consistent.
 *
 *
 * ============================================================================
 *
 * 3. Compile-Time Polymorphism
 * ----------------------------------------------------------------------------
 *
 * Method Overloading is called:
 *
 * Compile-Time Polymorphism
 *
 * or
 *
 * Static Polymorphism.
 *
 *
 * Why?
 *
 * Because Java determines which overloaded method to call during compilation.
 *
 *
 * Example:
 *
 * t1.openBrowser();
 *
 *              ↓
 *
 * No arguments
 *
 *              ↓
 *
 * Compiler selects:
 *
 * openBrowser()
 *
 *
 * Another call:
 *
 * t1.openBrowser("firefox");
 *
 *              ↓
 *
 * One String argument
 *
 *              ↓
 *
 * Compiler selects:
 *
 * openBrowser(String browser)
 *
 *
 * ============================================================================
 *
 * 4. Method Resolution
 * ----------------------------------------------------------------------------
 *
 * Java uses the following information to identify an overloaded method:
 *
 * ✔ Number of parameters
 * ✔ Parameter data types
 * ✔ Parameter order
 *
 *
 * Example:
 *
 * openBrowser()
 *
 * openBrowser(String browser)
 *
 * openBrowser(String browser, boolean headless)
 *
 *
 * All three can exist in the same class because their parameter lists differ.
 *
 *
 * ============================================================================
 *
 * 5. Syntax Breakdown
 * ----------------------------------------------------------------------------
 *
 * Example:
 *
 * void openBrowser(String browser)
 *
 *
 * void
 * ↓
 * Method does not return a value.
 *
 *
 * openBrowser
 * ↓
 * Method name.
 *
 *
 * String
 * ↓
 * Parameter data type.
 *
 *
 * browser
 * ↓
 * Parameter variable.
 *
 *
 * ============================================================================
 *
 * 6. Real-Time Selenium Framework Usage
 * ----------------------------------------------------------------------------
 *
 * A framework can provide multiple ways of creating a browser session.
 *
 * Example:
 *
 * public void openBrowser() {
 *     openBrowser("chrome");
 * }
 *
 *
 * public void openBrowser(String browser) {
 *
 *     if (browser.equalsIgnoreCase("chrome")) {
 *         // Create ChromeDriver
 *     }
 *
 *     else if (browser.equalsIgnoreCase("firefox")) {
 *         // Create FirefoxDriver
 *     }
 * }
 *
 *
 * Explanation:
 *
 * openBrowser()
 *      ↓
 * Uses default browser
 *
 *      ↓
 * Delegates to
 *
 * openBrowser("chrome")
 *
 *
 * openBrowser("firefox")
 *      ↓
 * Explicitly selects Firefox
 *
 *
 * Benefits:
 *
 * ✔ Simple API for default execution.
 *
 * ✔ Flexible API for browser-specific execution.
 *
 * ✔ Keeps method naming consistent.
 *
 * ✔ Reduces duplicate method names.
 *
 * ✔ Easier framework usage.
 *
 *
 * ============================================================================
 *
 * 7. Real-Time Framework Snippet - DriverFactory
 * ----------------------------------------------------------------------------
 *
 * Example:
 *
 * public WebDriver createDriver() {
 *     return createDriver("chrome");
 * }
 *
 *
 * public WebDriver createDriver(String browser) {
 *
 *     if (browser.equalsIgnoreCase("chrome")) {
 *         return new ChromeDriver();
 *     }
 *
 *     if (browser.equalsIgnoreCase("firefox")) {
 *         return new FirefoxDriver();
 *     }
 *
 *     throw new IllegalArgumentException("Unsupported browser");
 * }
 *
 *
 * Explanation:
 *
 * createDriver()
 *      ↓
 * Default browser flow
 *
 *      ↓
 * createDriver("chrome")
 *
 *
 * createDriver("firefox")
 *      ↓
 * Browser is explicitly selected
 *
 *
 * Benefits:
 *
 * ✔ Supports default execution.
 *
 * ✔ Supports configurable browser execution.
 *
 * ✔ Reduces duplicate implementation logic.
 *
 * ✔ Provides a clean DriverFactory API.
 *
 * ✔ Useful for local and CI/CD execution.
 *
 *
 * ============================================================================
 *
 * 8. Constructor Overloading vs Method Overloading
 * ----------------------------------------------------------------------------
 *
 * Constructor Overloading:
 *
 * Employee()
 * Employee(int id)
 * Employee(int id, String name)
 *
 *
 * Used to initialize objects in different ways.
 *
 *
 * Method Overloading:
 *
 * openBrowser()
 * openBrowser(String browser)
 *
 *
 * Used to perform the same logical operation with different inputs.
 *
 *
 * | Feature              | Constructor Overloading | Method Overloading |
 * |----------------------|-------------------------|--------------------|
 * | Name                 | Class name              | Method name        |
 * | Return type          | No return type          | May have return    |
 * | Purpose              | Object initialization   | Behavior variation |
 * | Polymorphism         | Compile-time            | Compile-time       |
 *
 *
 * ============================================================================
 *
 * 9. Method Overloading Rules
 * ----------------------------------------------------------------------------
 *
 * Valid:
 *
 * openBrowser()
 *
 * openBrowser(String browser)
 *
 * openBrowser(String browser, boolean headless)
 *
 *
 * Also valid:
 *
 * openBrowser(String browser)
 *
 * openBrowser(int browserNumber)
 *
 *
 * Because parameter types are different.
 *
 *
 * Not valid:
 *
 * int openBrowser(String browser)
 *
 * String openBrowser(String browser)
 *
 *
 * Return type alone cannot overload a method.
 *
 *
 * ============================================================================
 *
 * 10. Real-Time Framework Example - Page Object
 * ----------------------------------------------------------------------------
 *
 * Method overloading can also be useful in framework utilities.
 *
 * Example:
 *
 * public void click(String locator) {
 *     // click using locator
 * }
 *
 *
 * public void click(WebElement element) {
 *     // click using WebElement
 * }
 *
 *
 * Usage:
 *
 * click("#login");
 *
 * or:
 *
 * click(loginButton);
 *
 *
 * Explanation:
 *
 * Same logical operation:
 *
 * click()
 *
 * But different input types.
 *
 *
 * Benefits:
 *
 * ✔ Flexible utility API.
 *
 * ✔ Reusable methods.
 *
 * ✔ Cleaner test code.
 *
 * ✔ Less duplicate method naming.
 *
 *
 * ============================================================================
 *
 * 11. Real-Time API Automation Example
 * ----------------------------------------------------------------------------
 *
 * Example:
 *
 * sendRequest(String endpoint)
 *
 * sendRequest(String endpoint, String body)
 *
 * sendRequest(String endpoint, String body, Map<String,String> headers)
 *
 *
 * Explanation:
 *
 * Basic API request:
 *
 * sendRequest("/users")
 *
 *
 * API request with body:
 *
 * sendRequest("/users", requestBody)
 *
 *
 * API request with body and headers:
 *
 * sendRequest("/users", requestBody, headers)
 *
 *
 * The same operation is exposed through multiple overloaded methods.
 *
 *
 * Benefits:
 *
 * ✔ Flexible API client.
 *
 * ✔ Cleaner test code.
 *
 * ✔ Reusable framework methods.
 *
 * ✔ Supports different request scenarios.
 *
 *
 * ============================================================================
 *
 * 12. Method Overloading vs Method Overriding
 * ----------------------------------------------------------------------------
 *
 * | Feature              | Overloading             | Overriding             |
 * |----------------------|-------------------------|------------------------|
 * | Classes              | Same class              | Parent + Child         |
 * | Method Name          | Same                    | Same                   |
 * | Parameters            | Different               | Same                   |
 * | Resolution            | Compile Time             | Runtime                |
 * | Polymorphism          | Compile-Time             | Runtime                |
 *
 *
 * Easy way to remember:
 *
 * OVERLOADING
 * ↓
 * Same class
 * Different parameters
 * Compile time
 *
 *
 * OVERRIDING
 * ↓
 * Parent + Child
 * Same signature
 * Runtime
 *
 *
 * ============================================================================
 *
 * 13. JVM / Memory Understanding
 * ----------------------------------------------------------------------------
 *
 * Consider:
 *
 * WebAutomation t1 = new WebAutomation();
 *
 *
 * Stack:
 *
 * t1
 * ↓
 * Reference to WebAutomation object
 *
 *
 * Heap:
 *
 * WebAutomation object
 *
 *
 * When:
 *
 * t1.openBrowser("firefox");
 *
 * is compiled, Java determines that the method with:
 *
 * String
 *
 * parameter must be selected.
 *
 *
 * Therefore:
 *
 * openBrowser(String browser)
 *
 * is invoked.
 *
 *
 * Method overloading resolution happens at compile time.
 *
 *
 * ============================================================================
 *
 * 14. Interview Questions
 * ----------------------------------------------------------------------------
 *
 * Q1. What is Method Overloading?
 *
 * Answer:
 * Method Overloading means defining multiple methods with the same name but
 * different parameter lists.
 *
 *
 * Q2. Which type of polymorphism is Method Overloading?
 *
 * Answer:
 * Compile-Time Polymorphism or Static Polymorphism.
 *
 *
 * Q3. Can we overload a method by changing only its return type?
 *
 * Answer:
 * No.
 *
 * Return type alone is not sufficient for method overloading.
 *
 *
 * Q4. Can overloaded methods have different access modifiers?
 *
 * Answer:
 * Yes, provided their parameter lists are different.
 *
 *
 * Q5. Can static methods be overloaded?
 *
 * Answer:
 * Yes.
 *
 *
 * Q6. Can constructors be overloaded?
 *
 * Answer:
 * Yes.
 *
 * Constructors can have different parameter lists.
 *
 *
 * Q7. How does Java identify an overloaded method?
 *
 * Answer:
 * Java uses the method name and parameter list, including the number,
 * type, and order of parameters.
 *
 *
 * Q8. What is the difference between overloading and overriding?
 *
 * Answer:
 * Overloading uses different parameter lists and is resolved at compile time.
 * Overriding uses the same method signature in a child class and is resolved
 * at runtime.
 *
 *
 * ============================================================================
 *
 * 15. Best Practices
 * ----------------------------------------------------------------------------
 *
 * ✔ Keep overloaded methods logically related.
 *
 * ✔ Use meaningful method names.
 *
 * ✔ Avoid too many overloaded versions.
 *
 * ✔ Use method overloading to provide convenient APIs.
 *
 * ✔ Delegate overloaded methods to a common implementation when possible.
 *
 * ✔ Avoid ambiguous overloaded signatures.
 *
 * ✔ Keep framework APIs simple for test developers.
 *
 * ✔ Use constructor overloading for object initialization.
 *
 * ✔ Use method overloading for different ways of performing the same action.
 *
 *
 * ============================================================================
 *
 * 16. Time Complexity
 * ----------------------------------------------------------------------------
 *
 * Method overloading itself:
 *
 * O(1)
 *
 *
 * Why?
 *
 * Method selection happens during compilation and does not require an
 * algorithmic search during runtime.
 *
 *
 * However, the actual complexity depends on what the selected method does.
 *
 * Example:
 *
 * openBrowser()
 *
 * If it only prints a message:
 *
 * O(1)
 *
 *
 * If it launches a real browser:
 *
 * The practical execution time is dominated by browser startup,
 * not method overloading.
 *
 *
 * ============================================================================
 *
 * 17. Key Takeaway
 * ----------------------------------------------------------------------------
 *
 * The most important concept in this example is:
 *
 * openBrowser();
 *
 *             ↓
 * No parameters
 *             ↓
 * Compiler selects openBrowser()
 *
 *
 * openBrowser("firefox");
 *
 *             ↓
 * String parameter
 *             ↓
 * Compiler selects openBrowser(String)
 *
 *
 * Therefore:
 *
 * Same method name
 *        +
 * Different parameters
 *        ↓
 * Method Overloading
 *        ↓
 * Compile-Time Polymorphism
 *
 *
 * In a real SDET framework, method overloading helps create clean,
 * flexible and reusable APIs for browser handling, page actions,
 * API clients, test utilities and framework components.
 *
 * ============================================================================
 */