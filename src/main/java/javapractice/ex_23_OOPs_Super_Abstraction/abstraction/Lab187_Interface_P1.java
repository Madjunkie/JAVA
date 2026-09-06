package ex_23_OOPs_Super_Abstraction.abstraction;

/**
 * ============================================================================
 * Lab187_Interface_P1
 * ============================================================================
 *
 * Topic:
 *      Java Interface
 *
 * Concepts Covered:
 *      1. Interface
 *      2. implements keyword
 *      3. Multiple interfaces
 *      4. Abstract methods inside interface
 *      5. Default methods
 *      6. Static methods in interface
 *      7. Method overriding
 *      8. Abstraction
 *      9. Interface vs Abstract Class
 *     10. Real-time SDET framework usage
 *
 * Java Version:
 *      Java 17
 *
 * ============================================================================
 *
 * SIMPLE DEFINITION
 * ============================================================================
 *
 * Interface = Contract
 *
 * Interface tells a class:
 *
 *      "You MUST provide these behaviors."
 *
 * Example:
 *
 *      interface Brakes {
 *          void applyBreak();
 *      }
 *
 * This means:
 *
 *      Any class implementing Brakes
 *      MUST implement applyBreak().
 *
 * ============================================================================
 */

public class Lab187_Interface_P1 {

    //======================================================================
    // MAIN METHOD
    //======================================================================

    /**
     * main() is the starting point of Java program execution.
     *
     * Execution flow:
     *
     * main()
     *   ↓
     * Create Car2 object
     *   ↓
     * Call drive()
     *   ↓
     * startEngine()
     *   ↓
     * applyBreak()
     *   ↓
     * testEngine()
     *   ↓
     * Engine1.testEngineStatic()
     *   ↓
     * stopEngine()
     */
    public static void main(String[] args) {

        // Create an object of Car2.
        //
        // Car2 is a concrete class, so we can create its object.
        Car2 car2 = new Car2();

        // Call the drive() method of Car2.
        car2.drive();
    }
}


//======================================================================
// CAR2 CLASS
//======================================================================

/**
 * Car2 implements TWO interfaces:
 *
 *      Brakes
 *      Engine1
 *
 * Syntax:
 *
 *      class Car2 implements Brakes, Engine1
 *
 * This is very important.
 *
 * Java does NOT support multiple inheritance with classes:
 *
 *      class C extends A, B     // NOT allowed
 *
 * But Java DOES support multiple inheritance through interfaces:
 *
 *      class C implements A, B  // Allowed
 *
 * Therefore interfaces are very important in framework design.
 */
class Car2 implements Brakes, Engine1 {

    //==================================================================
    // DRIVE METHOD
    //==================================================================

    /**
     * drive() represents the complete driving workflow.
     *
     * It uses methods coming from:
     *
     *      Engine1
     *      Brakes
     *
     * Execution:
     *
     *      startEngine()
     *          ↓
     *      applyBreak()
     *          ↓
     *      testEngine()
     *          ↓
     *      testEngineStatic()
     *          ↓
     *      stopEngine()
     */
    void drive() {

        // Implemented from Engine1
        startEngine();

        // Implemented from Brakes
        applyBreak();

        // Default method inherited from Engine1
        testEngine();

        // Static method belonging to Engine1 interface
        Engine1.testEngineStatic();

        // Implemented from Engine1
        stopEngine();
    }


    //==================================================================
    // IMPLEMENTATION OF BRAKES INTERFACE
    //==================================================================

    /**
     * applyBreak() is declared in Brakes interface.
     *
     * Brakes says:
     *
     *      void applyBreak();
     *
     * Car2 provides the actual implementation.
     *
     * @Override tells the compiler that this method is overriding/
     * implementing a method declared by the interface.
     */
    @Override
    public void applyBreak() {

        System.out.println("applyBreak");
    }


    //==================================================================
    // IMPLEMENTATION OF ENGINE1 INTERFACE
    //==================================================================

    /**
     * startEngine() is declared in Engine1.
     *
     * Car2 provides the actual implementation.
     */
    @Override
    public void startEngine() {

        System.out.println("startEngine");
    }


    //==================================================================
    // IMPLEMENTATION OF ENGINE1 INTERFACE
    //==================================================================

    /**
     * stopEngine() is declared in Engine1.
     *
     * Car2 provides the actual implementation.
     */
    @Override
    public void stopEngine() {

        System.out.println("stopEngine");
    }
}


//======================================================================
// BRAKES INTERFACE
//======================================================================

/**
 * Brakes is an interface.
 *
 * Think of this as a CONTRACT.
 *
 * It says:
 *
 *      "Any class that wants to be a Brakes
 *       MUST provide applyBreak()."
 *
 * The interface does not care HOW the brake works.
 */
interface Brakes {

    /**
     * Abstract method.
     *
     * There is no method body.
     *
     * Car2 MUST implement this method.
     */
    void applyBreak();
}


//======================================================================
// ENGINE1 INTERFACE
//======================================================================

/**
 * Engine1 is another interface.
 *
 * It defines engine-related behavior.
 */
interface Engine1 {

    //==================================================================
    // ABSTRACT METHODS
    //==================================================================

    /**
     * Abstract method.
     *
     * Implementing class MUST provide the implementation.
     */
    void startEngine();


    /**
     * Abstract method.
     *
     * Implementing class MUST provide the implementation.
     */
    void stopEngine();


    //==================================================================
    // DEFAULT METHOD
    //==================================================================

    /**
     * Java allows interfaces to contain DEFAULT methods.
     *
     * A default method has a method body.
     *
     * This means implementing classes automatically receive this method.
     *
     * Car2 does NOT need to implement testEngine().
     */
    default void testEngine() {

        System.out.println("concrete Default");
    }


    //==================================================================
    // STATIC METHOD
    //==================================================================

    /**
     * Java interfaces can also contain STATIC methods.
     *
     * Static interface methods belong to the interface itself.
     *
     * They are NOT inherited by implementing classes in the same way
     * default methods are.
     *
     * Therefore we call it using:
     *
     *      Engine1.testEngineStatic();
     *
     * NOT:
     *
     *      car2.testEngineStatic();   // Not allowed
     */
    static void testEngineStatic() {

        System.out.println("concrete Static");
    }
}


/*
===============================================================================
EXPECTED OUTPUT
===============================================================================

startEngine
applyBreak
concrete Default
concrete Static
stopEngine


===============================================================================
EXECUTION FLOW
===============================================================================

main()
  |
  ↓
Car2 car2 = new Car2()
  |
  ↓
car2.drive()
  |
  +----> startEngine()
  |          ↓
  |       "startEngine"
  |
  +----> applyBreak()
  |          ↓
  |       "applyBreak"
  |
  +----> testEngine()
  |          ↓
  |       Engine1 default method
  |          ↓
  |       "concrete Default"
  |
  +----> Engine1.testEngineStatic()
  |          ↓
  |       "concrete Static"
  |
  +----> stopEngine()
             ↓
          "stopEngine"


===============================================================================
1. WHAT IS AN INTERFACE?
===============================================================================

Interface = Contract

Example:

interface Brakes {

    void applyBreak();
}

It tells the implementing class:

"You must have applyBreak()."


===============================================================================
2. WHY DO WE NEED INTERFACES?
===============================================================================

Interfaces provide:

1. Abstraction
2. Loose coupling
3. Multiple inheritance
4. Standard contracts
5. Polymorphism
6. Flexible framework design


===============================================================================
3. implements KEYWORD
===============================================================================

When a class uses an interface:

class Car2 implements Brakes

It means:

Car2 promises to follow Brakes contract.


Multiple interfaces:

class Car2 implements Brakes, Engine1

This is allowed.

So:

Car2
  |
  +------ implements Brakes
  |
  +------ implements Engine1


===============================================================================
4. ABSTRACT METHODS IN INTERFACE
===============================================================================

interface Engine1 {

    void startEngine();

    void stopEngine();
}

These methods do not have implementation.

Car2 MUST implement them:

@Override
public void startEngine() {
    System.out.println("startEngine");
}

@Override
public void stopEngine() {
    System.out.println("stopEngine");
}


===============================================================================
5. WHY public?
===============================================================================

Interface methods are implicitly public.

So:

interface Brakes {

    void applyBreak();
}

is effectively:

interface Brakes {

    public abstract void applyBreak();
}

Therefore the implementation cannot reduce visibility.

This is valid:

public void applyBreak()

This is NOT valid:

private void applyBreak()

because private has weaker accessibility than public.


===============================================================================
6. DEFAULT METHOD
===============================================================================

Java 8 introduced default methods in interfaces.

Example:

default void testEngine() {

    System.out.println("concrete Default");
}

Now the interface provides a ready-made implementation.

Car2 automatically gets it.

Therefore:

Car2 car2 = new Car2();

car2.testEngine();

works.


===============================================================================
7. WHY WERE DEFAULT METHODS INTRODUCED?
===============================================================================

Imagine an interface already used by 1,000 classes.

interface Engine1 {

    void startEngine();
    void stopEngine();
}

Later we want to add:

void testEngine();

If it were an abstract method, all 1,000 classes would need to implement it.

That could break existing implementations.

Default methods solve this:

default void testEngine() {
    System.out.println("Testing engine");
}

Existing classes automatically receive the implementation.


===============================================================================
8. STATIC METHOD IN INTERFACE
===============================================================================

Example:

static void testEngineStatic() {

    System.out.println("concrete Static");
}

Static methods belong to the interface itself.

Therefore:

Engine1.testEngineStatic();

Correct.

Not:

car2.testEngineStatic();

Static interface methods are not inherited as instance methods by implementing classes.


===============================================================================
9. DEFAULT vs STATIC
===============================================================================

| Feature | Default | Static |
|---|---|---|
| Has body | Yes | Yes |
| Called using object | Yes | No |
| Called using interface | Yes, possible | Yes |
| Inherited by implementation class | Yes | No |
| Can be overridden | Yes | No |
| Purpose | Common behavior | Utility/helper behavior |

Example:

default void testEngine() {
}

Call:

car2.testEngine();


Static:

static void testEngineStatic() {
}

Call:

Engine1.testEngineStatic();


===============================================================================
10. INTERFACE vs ABSTRACT CLASS
===============================================================================

ABSTRACT CLASS

abstract class Car {

    abstract void start();

    void stop() {
    }
}

INTERFACE

interface Engine {

    void start();

    void stop();
}


Major difference:

A class can extend only ONE class:

class Alto extends Car


But a class can implement MULTIPLE interfaces:

class Alto implements Engine, Brakes, Lights


This is one of the biggest advantages of interfaces.


===============================================================================
11. MULTIPLE INHERITANCE
===============================================================================

Java does NOT allow:

class Car extends Engine, Brakes {
}

Why?

Because it can create ambiguity.

But Java allows:

class Car implements Engine, Brakes {
}

Therefore:

                  Car2
                 /    \
                ↓      ↓
             Brakes   Engine1


This is called multiple inheritance through interfaces.


===============================================================================
12. INTERFACE + POLYMORPHISM
===============================================================================

This is extremely important for automation frameworks.

We can write:

Engine1 engine = new Car2();

engine.startEngine();
engine.stopEngine();

Notice:

Reference type:

Engine1

Actual object:

Car2


This is runtime polymorphism.


===============================================================================
13. REAL-TIME SELENIUM EXAMPLE
===============================================================================

Interfaces are heavily used in automation framework architecture.

Example:

public interface Browser {

    void startBrowser();

    void closeBrowser();
}

Then:

public class ChromeBrowser implements Browser {

    @Override
    public void startBrowser() {
        System.out.println("Starting Chrome");
    }

    @Override
    public void closeBrowser() {
        System.out.println("Closing Chrome");
    }
}

Another implementation:

public class FirefoxBrowser implements Browser {

    @Override
    public void startBrowser() {
        System.out.println("Starting Firefox");
    }

    @Override
    public void closeBrowser() {
        System.out.println("Closing Firefox");
    }
}


Now test/framework code can use:

Browser browser = new ChromeBrowser();

browser.startBrowser();


We can later change:

Browser browser = new FirefoxBrowser();

without changing the code that uses Browser.


===============================================================================
14. REAL-TIME SELENIUM DRIVER CONCEPT
===============================================================================

You already use Selenium.

You may write:

WebDriver driver = new ChromeDriver();

Here:

WebDriver = interface

ChromeDriver = implementation class


Conceptually:

WebDriver
    ↑
    |
ChromeDriver


This is exactly the interface concept you are learning here.


===============================================================================
15. WHY THIS IS IMPORTANT FOR SENIOR SDET
===============================================================================

As a Senior SDET, you should avoid tightly coupling your framework
to concrete implementations whenever possible.

Bad design:

ChromeDriver driver = new ChromeDriver();

Everywhere in the framework.

Better:

WebDriver driver = new ChromeDriver();


Now your framework works with the WebDriver contract.

You can later use:

WebDriver driver = new FirefoxDriver();

or:

WebDriver driver = new EdgeDriver();


The consuming code does not need to know the exact implementation.


===============================================================================
16. REAL FRAMEWORK ARCHITECTURE
===============================================================================

A simplified automation framework could look like:

             WebDriver
                 |
       -----------------------
       |          |          |
       ↓          ↓          ↓
 ChromeDriver FirefoxDriver EdgeDriver


Your framework interacts with:

WebDriver

instead of directly depending everywhere on:

ChromeDriver


This gives:

Loose Coupling
     ↓
Flexibility
     ↓
Maintainability
     ↓
Scalability


===============================================================================
17. INTERFACE + PAGE OBJECT MODEL
===============================================================================

You can also define contracts for pages.

Example:

public interface LoginPageActions {

    void enterUsername(String username);

    void enterPassword(String password);

    void clickLogin();
}


Implementation:

public class LoginPage implements LoginPageActions {

    @Override
    public void enterUsername(String username) {
        // Selenium code
    }

    @Override
    public void enterPassword(String password) {
        // Selenium code
    }

    @Override
    public void clickLogin() {
        // Selenium code
    }
}


Now the test can depend on:

LoginPageActions

rather than tightly depending on implementation details.


===============================================================================
18. INTERFACE + API AUTOMATION
===============================================================================

For REST Assured framework design:

public interface ApiClient {

    void get();

    void post();
}


Implementation:

public class UserApiClient implements ApiClient {

    @Override
    public void get() {
        // REST Assured GET request
    }

    @Override
    public void post() {
        // REST Assured POST request
    }
}


This allows different API clients to follow the same contract.


===============================================================================
19. INTERFACE + FACTORY PATTERN
===============================================================================

Interfaces become extremely powerful with design patterns.

Example:

Browser browser = BrowserFactory.getBrowser("chrome");

browser.startBrowser();


Factory decides:

"Which implementation should I create?"

Framework uses:

Browser

This creates:

Factory
   ↓
Interface
   ↓
Concrete Implementation


This is a very common Senior SDET framework design.


===============================================================================
20. INTERFACE + DEPENDENCY INJECTION
===============================================================================

Another important Senior SDET concept:

Dependency Injection.

Example:

public class LoginTest {

    private final Browser browser;

    public LoginTest(Browser browser) {
        this.browser = browser;
    }
}


Now:

LoginTest test =
        new LoginTest(new ChromeBrowser());


Later:

LoginTest test =
        new LoginTest(new FirefoxBrowser());


The LoginTest does not care about the concrete browser.

It depends on the interface.

This is called:

PROGRAM TO AN INTERFACE

rather than:

PROGRAM TO AN IMPLEMENTATION.


===============================================================================
21. ENCAPSULATION + ABSTRACTION + INTERFACE
===============================================================================

These concepts work together.

ENCAPSULATION

    Hide data
       ↓
    private fields
       ↓
    getters/setters


ABSTRACTION

    Hide implementation details
       ↓
    expose required behavior


INTERFACE

    Define a contract
       ↓
    implementation classes provide behavior


Example:

WebDriver driver = new ChromeDriver();


Here:

WebDriver
    ↓
Interface / abstraction / contract

ChromeDriver
    ↓
Concrete implementation


===============================================================================
22. JVM CONCEPT
===============================================================================

When this executes:

Car2 car2 = new Car2();

Conceptually:

STACK
  |
  | car2 reference
  |
  +----------------------+
                         |
                         ↓
                      HEAP
                    Car2 object


When:

car2.drive();

Java executes the method using the object referenced by car2.


===============================================================================
23. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can we create an object of an interface?

No.

This is invalid:

Brakes brakes = new Brakes();


Because Brakes is an interface and does not provide a concrete object
implementation.


But this is valid:

Brakes brakes = new Car2();


Because Car2 implements Brakes.


===============================================================================
24. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can an interface have variables?

Yes.

Interface fields are implicitly:

public static final


Example:

interface Config {

    int TIMEOUT = 30;
}


This is effectively:

public static final int TIMEOUT = 30;


Therefore it behaves like a constant.


===============================================================================
25. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can an interface have a constructor?

No.

Because we cannot directly create an object of an interface.


===============================================================================
26. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can an interface extend another interface?

Yes.

Example:

interface Engine {
    void start();
}

interface AdvancedEngine extends Engine {
    void turbo();
}


A class implementing AdvancedEngine must satisfy both contracts.


===============================================================================
27. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can an interface extend multiple interfaces?

Yes.

Example:

interface Car
        extends Engine, Brakes {

}


This is another place where Java supports multiple inheritance.


===============================================================================
28. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can a class implement multiple interfaces?

Yes.

Your code demonstrates this:

class Car2 implements Brakes, Engine1


===============================================================================
29. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can a default method be overridden?

Yes.

For example:

class Car2 implements Engine1 {

    @Override
    public void testEngine() {

        System.out.println("Car2 engine test");
    }
}


Now Car2's implementation will be used.


===============================================================================
30. IMPORTANT INTERVIEW QUESTION
===============================================================================

Q: Can a static interface method be overridden?

No.

Static methods belong to the interface.

You call:

Engine1.testEngineStatic();


===============================================================================
31. COMMON BEGINNER MISTAKE
===============================================================================

Mistake:

class Car2 implements Brakes {

    void applyBreak() {
    }
}


This causes a visibility problem because interface methods are public.

Correct:

public void applyBreak() {
}


===============================================================================
32. COMMON SPELLING ISSUE IN YOUR CODE
===============================================================================

You have:

applyBreak()

Technically, the conventional English spelling is:

applyBrake()

because the automobile component is called a "brake".

Your Java code works correctly, but in a real framework use meaningful
and correctly spelled names.

Example:

void applyBrake();


===============================================================================
33. SENIOR SDET BEST PRACTICES
===============================================================================

1. Program to interfaces where it improves flexibility.

2. Keep interfaces focused.

3. Do not create huge interfaces containing unrelated methods.

4. Prefer meaningful contracts.

5. Use @Override.

6. Use default methods carefully.

7. Use static interface methods for utility behavior that belongs
   conceptually to the interface.

8. Use interfaces with Factory and Dependency Injection patterns.

9. Use interfaces to reduce tight coupling.

10. In Selenium, understand why:

        WebDriver driver = new ChromeDriver();

   is better architecture than making every class depend directly
   on ChromeDriver.


===============================================================================
34. SENIOR SDET MENTAL MODEL
===============================================================================

Remember this:

INTERFACE
    ↓
CONTRACT
    ↓
WHAT should happen?
    ↓
IMPLEMENTATION
    ↓
HOW should it happen?
    ↓
POLYMORPHISM
    ↓
Framework can work with different implementations


Example:

WebDriver
    ↓
Contract

ChromeDriver / FirefoxDriver / EdgeDriver
    ↓
Implementations


===============================================================================
35. FINAL SUMMARY
===============================================================================

Your code demonstrates:

✓ Interface
✓ implements keyword
✓ Multiple interfaces
✓ Abstract interface methods
✓ Method implementation
✓ @Override
✓ Default method
✓ Static interface method
✓ Abstraction
✓ Multiple inheritance through interfaces
✓ Polymorphism
✓ Loose coupling
✓ Selenium framework architecture


The most important line to remember is:

    class Car2 implements Brakes, Engine1


It means:

    Car2
      ↓
    promises to follow Brakes contract
      +
    promises to follow Engine1 contract


And this:

    WebDriver driver = new ChromeDriver();


is the same architectural idea you will see constantly in
real Selenium automation frameworks.


===============================================================================
END OF Lab187_Interface_P1
===============================================================================
*/