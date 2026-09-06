package javapractice.ex_20_OOPs_Polymorphism.methodoveridding;

/**
 * ============================================================================
 * Lab189_MOverriding
 * ============================================================================
 * Concept:
 * Demonstrates Method Overriding and Runtime Polymorphism.
 *
 * Method Overriding occurs when a child class provides its own implementation
 * of a method that is already defined in the parent class.
 *
 * This example also demonstrates:
 *
 * 1. Inheritance
 * 2. Method Overriding
 * 3. @Override annotation
 * 4. Parent Reference + Parent Object
 * 5. Child Reference + Child Object
 * 6. Parent Reference + Child Object
 * 7. Runtime Polymorphism
 * 8. Dynamic Method Dispatch
 *
 * Important Rule:
 *
 * Reference Type -> Determines which members can be accessed.
 * Actual Object  -> Determines which overridden method executes at runtime.
 * ============================================================================
 */
public class Lab189_MOverriding {

    //==========================================================================
    // main()
    //
    // Purpose:
    // Demonstrates different combinations of reference types and object types.
    //
    // The most important example is:
    //
    // Father f2 = new Pramod();
    //
    // This demonstrates Runtime Polymorphism / Dynamic Method Dispatch.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Example 1:
        // Child Reference + Child Object
        //======================================================================
        //
        // Reference Type -> Pramod
        // Actual Object  -> Pramod
        //
        // Since Pramod contains its own overridden home() method,
        // Pramod.home() will execute.
        //
        // Flow:
        //
        // Pramod p1
        //      ↓
        // new Pramod()
        //      ↓
        // Pramod object created
        //      ↓
        // p1.home()
        //      ↓
        // Pramod.home()
        //      ↓
        // 3BHK
        //======================================================================

        System.out.println("========== Child Reference + Child Object ==========");

        Pramod p1 = new Pramod();

        p1.home();


        //======================================================================
        // Example 2:
        // Parent Reference + Parent Object
        //======================================================================
        //
        // Reference Type -> Father
        // Actual Object  -> Father
        //
        // The actual object is Father.
        // Therefore Father.home() executes.
        //
        // Flow:
        //
        // Father f1
        //      ↓
        // new Father()
        //      ↓
        // Father object created
        //      ↓
        // f1.home()
        //      ↓
        // Father.home()
        //      ↓
        // 2BHK
        //======================================================================

        System.out.println("\n========== Parent Reference + Parent Object ==========");

        Father f1 = new Father();

        f1.home();


        //======================================================================
        // Example 3:
        // Parent Reference + Child Object
        //======================================================================
        //
        // This is the MOST IMPORTANT example.
        //
        // Reference Type -> Father
        // Actual Object  -> Pramod
        //
        // Pramod extends Father.
        //
        // Therefore:
        //
        // Pramod IS-A Father
        //
        // So this assignment is valid:
        //
        // Father f2 = new Pramod();
        //
        // When f2.home() is executed, Java checks the actual object
        // at runtime.
        //
        // Actual object = Pramod
        //
        // Pramod has overridden home().
        //
        // Therefore:
        //
        // Pramod.home() executes.
        //
        // Flow:
        //
        // Father f2
        //      ↓
        // Reference Type = Father
        //      ↓
        // new Pramod()
        //      ↓
        // Actual Object = Pramod
        //      ↓
        // f2.home()
        //      ↓
        // JVM checks actual object
        //      ↓
        // Pramod overrides home()
        //      ↓
        // Pramod.home()
        //      ↓
        // 3BHK
        //======================================================================

        System.out.println("\n========== Parent Reference + Child Object ==========");

        Father f2 = new Pramod();

        f2.home();


        //======================================================================
        // Example 4:
        // Child Reference + Parent Object
        //======================================================================
        //
        // This is NOT allowed.
        //
        // Pramod p2 = new Father();
        //
        // Compile-Time Error.
        //
        // Why?
        //
        // Pramod IS-A Father        -> TRUE
        // Father IS-A Pramod        -> FALSE
        //
        // A parent object is not automatically a child object.
        //
        // Therefore the following code is commented:
        //
        // Pramod p2 = new Father();
        //
        //======================================================================

        // Pramod p2 = new Father();  // Compile-Time Error
    }


    //==========================================================================
    // Father Class
    //
    // Purpose:
    // Acts as the parent class.
    //
    // It provides the original implementation of home().
    //==========================================================================

    static class Father {

        //======================================================================
        // home()
        //
        // Purpose:
        // Represents the parent implementation of home().
        //
        // Action:
        // Prints the father's house type.
        //
        // This method will be overridden by the child class.
        //======================================================================

        void home() {

            System.out.println("2BHK");
        }
    }


    //==========================================================================
    // Pramod Class
    //
    // Purpose:
    // Demonstrates inheritance and method overriding.
    //
    // Pramod inherits from Father and provides its own implementation
    // of the home() method.
    //==========================================================================

    static class Pramod extends Father {

        //======================================================================
        // home()
        //
        // Purpose:
        // Overrides Father's home() method.
        //
        // Concept:
        // Method Overriding.
        //
        // The @Override annotation tells the compiler that this method
        // is intentionally overriding a method from the parent class.
        //
        //======================================================================

        @Override
        void home() {

            System.out.println("3BHK");
        }
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is Method Overriding?
     * ------------------------------------------------------------------------
     *
     * Method Overriding occurs when a child class provides its own
     * implementation of a method already defined in the parent class.
     *
     * Parent:
     *
     * class Father {
     *
     *     void home() {
     *         System.out.println("2BHK");
     *     }
     * }
     *
     * Child:
     *
     * class Pramod extends Father {
     *
     *     @Override
     *     void home() {
     *         System.out.println("3BHK");
     *     }
     * }
     *
     * The child changes the behavior inherited from the parent.
     *
     * ------------------------------------------------------------------------
     * 2. Why Use Method Overriding?
     * ------------------------------------------------------------------------
     *
     * Different child classes can provide different implementations
     * of the same parent behavior.
     *
     * Without overriding:
     *
     * Every child would have to use the same parent implementation.
     *
     * With overriding:
     *
     * Parent
     *   ↓
     * Common contract / behavior
     *
     * Child
     *   ↓
     * Specific implementation
     *
     * Benefits:
     *
     * ✔ Runtime flexibility
     * ✔ Loose coupling
     * ✔ Reusability
     * ✔ Maintainability
     * ✔ Extensibility
     *
     * ------------------------------------------------------------------------
     * 3. Runtime Polymorphism
     * ------------------------------------------------------------------------
     *
     * Method overriding is an example of Runtime Polymorphism.
     *
     * Example:
     *
     * Father f2 = new Pramod();
     *
     * f2.home();
     *
     * At compile time:
     *
     * Reference type = Father
     *
     * The compiler verifies that Father has home().
     *
     * At runtime:
     *
     * Actual object = Pramod
     *
     * Therefore Pramod.home() executes.
     *
     * ------------------------------------------------------------------------
     * 4. Dynamic Method Dispatch
     * ------------------------------------------------------------------------
     *
     * Dynamic Method Dispatch is the mechanism through which Java
     * determines the overridden method implementation at runtime.
     *
     * Execution:
     *
     * Father f2 = new Pramod();
     *
     *          ↓
     *
     * Reference Type = Father
     *
     *          ↓
     *
     * Actual Object = Pramod
     *
     *          ↓
     *
     * f2.home()
     *
     *          ↓
     *
     * JVM identifies actual object
     *
     *          ↓
     *
     * Pramod overrides home()
     *
     *          ↓
     *
     * Pramod.home()
     *
     * ------------------------------------------------------------------------
     * 5. Reference Type vs Object Type
     * ------------------------------------------------------------------------
     *
     * This is one of the most important concepts to remember.
     *
     * Example:
     *
     * Father f2 = new Pramod();
     *
     * Reference Type:
     *
     * Father
     *
     * Actual Object Type:
     *
     * Pramod
     *
     * Remember:
     *
     * Reference Type
     *      ↓
     * Determines what members are accessible.
     *
     * Actual Object Type
     *      ↓
     * Determines which overridden implementation executes.
     *
     * ------------------------------------------------------------------------
     * 6. Why is this valid?
     * ------------------------------------------------------------------------
     *
     * Father f2 = new Pramod();
     *
     * Because:
     *
     * Pramod extends Father
     *
     * Therefore:
     *
     * Pramod IS-A Father
     *
     * This is called Upcasting.
     *
     * Example:
     *
     * Father f = new Pramod();
     *
     * The Pramod object is being referenced using a Father reference.
     *
     * ------------------------------------------------------------------------
     * 7. Why is this invalid?
     * ------------------------------------------------------------------------
     *
     * Pramod p = new Father();
     *
     * This is invalid.
     *
     * Why?
     *
     * Father IS-A Pramod
     *
     * is false.
     *
     * A Father object may not contain the behavior/state specific
     * to Pramod.
     *
     * Therefore Java prevents this assignment at compile time.
     *
     * ------------------------------------------------------------------------
     * 8. @Override Annotation
     * ------------------------------------------------------------------------
     *
     * The @Override annotation tells the compiler:
     *
     * "This method is intended to override a parent method."
     *
     * Example:
     *
     * @Override
     * void home() {
     *     System.out.println("3BHK");
     * }
     *
     * If the method does not correctly override a parent method,
     * the compiler reports an error.
     *
     * Benefits:
     *
     * ✔ Prevents accidental method overloading
     * ✔ Detects spelling mistakes
     * ✔ Improves readability
     * ✔ Makes developer intention clear
     *
     * Best Practice:
     *
     * Always use @Override when overriding a method.
     *
     * ------------------------------------------------------------------------
     * 9. Internal JVM / Memory Understanding
     * ------------------------------------------------------------------------
     *
     * Example:
     *
     * Father f2 = new Pramod();
     *
     * Conceptually:
     *
     * STACK
     * -----------------------------
     * f2
     * |
     * | reference
     * ↓
     *
     * HEAP
     * -----------------------------
     * Pramod Object
     * -----------------------------
     *
     * The reference variable f2 is associated with the Father type,
     * but the actual object created in the heap is a Pramod object.
     *
     * When f2.home() is called, runtime dispatch selects the
     * overridden implementation in Pramod.
     *
     * ------------------------------------------------------------------------
     * 10. Real-Time SDET Framework Usage
     * ------------------------------------------------------------------------
     *
     * Method overriding is useful when an automation framework has
     * common behavior but different implementations.
     *
     * Example 1: Browser Abstraction
     * ------------------------------------------------------------------------
     *
     * Parent:
     *
     * class Browser {
     *
     *     void start() {
     *         System.out.println("Starting Browser");
     *     }
     * }
     *
     * Child:
     *
     * class ChromeBrowser extends Browser {
     *
     *     @Override
     *     void start() {
     *         System.out.println("Starting Chrome");
     *     }
     * }
     *
     * Another child:
     *
     * class FirefoxBrowser extends Browser {
     *
     *     @Override
     *     void start() {
     *         System.out.println("Starting Firefox");
     *     }
     * }
     *
     * Framework usage:
     *
     * Browser browser = new ChromeBrowser();
     * browser.start();
     *
     * Explanation:
     *
     * Browser browser
     *      ↓
     * Creates a parent reference.
     *
     * new ChromeBrowser()
     *      ↓
     * Creates the actual ChromeBrowser object.
     *
     * browser.start()
     *      ↓
     * Runtime checks the actual object.
     *
     * ChromeBrowser overrides start().
     *
     *      ↓
     *
     * ChromeBrowser.start() executes.
     *
     * Benefits:
     *
     * ✔ Framework can work with Browser abstraction.
     * ✔ New browser implementations can be added.
     * ✔ Reduces tight coupling.
     * ✔ Improves maintainability.
     * ✔ Supports scalable framework architecture.
     *
     * ------------------------------------------------------------------------
     * Example 2: Page Object Framework
     * ------------------------------------------------------------------------
     *
     * Parent:
     *
     * class BasePage {
     *
     *     void load() {
     *         System.out.println("Loading page");
     *     }
     * }
     *
     * Child:
     *
     * class LoginPage extends BasePage {
     *
     *     @Override
     *     void load() {
     *         System.out.println("Loading Login Page");
     *     }
     * }
     *
     * Framework code:
     *
     * BasePage page = new LoginPage();
     * page.load();
     *
     * Explanation:
     *
     * BasePage page
     *      ↓
     * Framework works with the common parent type.
     *
     * new LoginPage()
     *      ↓
     * Actual page implementation is LoginPage.
     *
     * page.load()
     *      ↓
     * LoginPage.load() executes.
     *
     * Benefits:
     *
     * ✔ Common framework logic can work with multiple pages.
     * ✔ Child pages can customize behavior.
     * ✔ Reduces duplicated framework code.
     * ✔ Easier to extend the framework.
     *
     * ------------------------------------------------------------------------
     * Example 3: API Automation
     * ------------------------------------------------------------------------
     *
     * Parent:
     *
     * class APIClient {
     *
     *     void sendRequest() {
     *         System.out.println("Sending API request");
     *     }
     * }
     *
     * Child:
     *
     * class GetClient extends APIClient {
     *
     *     @Override
     *     void sendRequest() {
     *         System.out.println("Sending GET request");
     *     }
     * }
     *
     * Another child:
     *
     * class PostClient extends APIClient {
     *
     *     @Override
     *     void sendRequest() {
     *         System.out.println("Sending POST request");
     *     }
     * }
     *
     * Usage:
     *
     * APIClient client = new GetClient();
     * client.sendRequest();
     *
     * client = new PostClient();
     * client.sendRequest();
     *
     * Explanation:
     *
     * The framework uses APIClient as the common abstraction.
     *
     * The actual implementation can change at runtime.
     *
     * Benefits:
     *
     * ✔ Loose coupling
     * ✔ Easy implementation replacement
     * ✔ Better scalability
     * ✔ Cleaner framework architecture
     *
     * ------------------------------------------------------------------------
     * 11. Real-Time Framework Design Pattern
     * ------------------------------------------------------------------------
     *
     * Method overriding is frequently combined with:
     *
     * ✔ Inheritance
     * ✔ Interfaces
     * ✔ Abstraction
     * ✔ Factory Pattern
     * ✔ Strategy Pattern
     * ✔ Dependency Injection
     *
     * Example:
     *
     * Browser browser = BrowserFactory.getBrowser("chrome");
     *
     * browser.start();
     *
     * The factory can return different child implementations while
     * the framework continues to work with the parent abstraction.
     *
     * ------------------------------------------------------------------------
     * 12. Overriding vs Overloading
     * ------------------------------------------------------------------------
     *
     * Method Overriding
     * -----------------------------
     * Parent-child relationship
     * Same method signature
     * Runtime polymorphism
     * Child changes parent behavior
     *
     * Method Overloading
     * -----------------------------
     * Same method name
     * Different parameter list
     * Compile-time polymorphism
     * Usually within the same class
     *
     * ------------------------------------------------------------------------
     * 13. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What is Method Overriding?
     *
     * Answer:
     * Method Overriding occurs when a child class provides its own
     * implementation of a method already defined in the parent class.
     *
     * ------------------------------------------------
     *
     * Q2. Is Method Overriding compile-time or runtime polymorphism?
     *
     * Answer:
     * Runtime polymorphism.
     *
     * ------------------------------------------------
     *
     * Q3. What is Dynamic Method Dispatch?
     *
     * Answer:
     * It is the mechanism where Java determines the overridden method
     * implementation at runtime based on the actual object.
     *
     * ------------------------------------------------
     *
     * Q4. What happens here?
     *
     * Father f2 = new Pramod();
     * f2.home();
     *
     * Answer:
     * Pramod.home() executes because the actual object is Pramod.
     *
     * ------------------------------------------------
     *
     * Q5. Why is this invalid?
     *
     * Pramod p = new Father();
     *
     * Answer:
     * Because a Father object is not necessarily a Pramod object.
     *
     * ------------------------------------------------
     *
     * Q6. Why do we use @Override?
     *
     * Answer:
     * It allows the compiler to verify that the child method correctly
     * overrides a parent method.
     *
     * ------------------------------------------------
     *
     * Q7. What is Upcasting?
     *
     * Answer:
     * Assigning a child object to a parent reference.
     *
     * Example:
     *
     * Father f = new Pramod();
     *
     * ------------------------------------------------
     *
     * Q8. What determines the overridden method implementation?
     *
     * Answer:
     * The actual object type determines the implementation at runtime.
     *
     * ------------------------------------------------
     *
     * Q9. Why is Method Overriding useful in automation frameworks?
     *
     * Answer:
     * It allows common framework code to work with different
     * implementations while keeping the framework loosely coupled,
     * maintainable, and extensible.
     *
     * ------------------------------------------------
     *
     * Q10. Can static methods participate in runtime overriding?
     *
     * Answer:
     * No. Static methods are associated with the class and are hidden,
     * rather than overridden using runtime polymorphism.
     *
     * ------------------------------------------------------------------------
     * 14. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Always use @Override when overriding methods.
     *
     * ✔ Keep parent classes focused on common behavior.
     *
     * ✔ Keep child classes focused on specialized behavior.
     *
     * ✔ Avoid unnecessary inheritance.
     *
     * ✔ Prefer interfaces or abstractions for large framework designs
     *   when appropriate.
     *
     * ✔ Follow SOLID principles.
     *
     * ✔ Follow the Liskov Substitution Principle when designing
     *   parent-child relationships.
     *
     * ✔ Keep overridden behavior consistent with the parent contract.
     *
     * ------------------------------------------------------------------------
     * 15. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Method dispatch itself is generally considered O(1) for normal
     * object-oriented method invocation.
     *
     * The actual complexity depends on the logic implemented inside
     * the overridden method.
     *
     * In this example:
     *
     * home()
     *
     * only prints a fixed value.
     *
     * Therefore the operation is effectively O(1).
     *
     * ========================================================================
     */
}