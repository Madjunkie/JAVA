package ex_23_OOPs_Super_Abstraction.abstraction;

/**
 * ============================================================================
 * Lab188_Interface_P2
 * ============================================================================
 *
 * Topic:
 *      Interface + Multiple Interfaces + Abstract Class
 *
 * Concepts Covered:
 *      1. Multiple interfaces
 *      2. Same method in multiple interfaces
 *      3. Interface + abstract class together
 *      4. Method overriding
 *      5. Multiple inheritance through interfaces
 *      6. Contract merging
 *      7. Runtime polymorphism
 *      8. Real-time SDET usage
 *
 * ============================================================================
 *
 * IMPORTANT IDEA
 * ============================================================================
 *
 * Java allows a class to:
 *
 *      extend ONE class
 *
 * but implement:
 *
 *      MULTIPLE interfaces
 *
 * Example:
 *
 *      class SON extends Mother implements F1, F2
 *
 *
 * This means:
 *
 *      SON
 *       |
 *       +------ extends Mother
 *       |
 *       +------ implements F1
 *       |
 *       +------ implements F2
 *
 * ============================================================================
 */

public class Lab188_Interface_P2 {

    //======================================================================
    // MAIN METHOD
    //======================================================================

    /*
     * There is currently no main() method in your original code.
     *
     * Therefore, if you run Lab188_Interface_P2 directly,
     * Java will not have a starting point.
     *
     * We will add a main() method below for learning purposes.
     */

    public static void main(String[] args) {

        // Create an object of SON.
        SON son = new SON();

        // Call icm1().
        //
        // This method is required because F1 declares icm1().
        son.icm1();

        // Call money().
        //
        // SON provides the implementation.
        son.money();
    }
}


//======================================================================
// INTERFACE F1
//======================================================================

/**
 * F1 is an interface.
 *
 * It defines two contracts:
 *
 *      icm1()
 *      money()
 */
interface F1 {

    /**
     * Abstract interface method.
     *
     * SON must implement this method.
     */
    void icm1();


    /**
     * Abstract interface method.
     *
     * SON must implement this method.
     */
    void money();
}


//======================================================================
// INTERFACE F2
//======================================================================

/**
 * F2 is another interface.
 *
 * It also defines:
 *
 *      money()
 *
 * Notice that F1 and F2 both have the SAME method signature.
 */
interface F2 {

    /**
     * Abstract interface method.
     *
     * F2 requires an implementation of money().
     */
    void money();
}


//======================================================================
// ABSTRACT CLASS MOTHER
//======================================================================

/**
 * Mother is an abstract class.
 *
 * It also declares:
 *
 *      money()
 *
 * Notice:
 *
 *      F1       → money()
 *      F2       → money()
 *      Mother   → money()
 *
 * All three are asking SON to provide money().
 */
abstract class Mother {

    /**
     * Abstract method.
     *
     * Mother says:
     *
     *      "Any concrete child must provide money()."
     */
    abstract void money();
}


//======================================================================
// SON CLASS
//======================================================================

/**
 * SON is doing TWO things:
 *
 *      extends Mother
 *
 *      implements F1, F2
 *
 * This is completely valid Java.
 */
class SON extends Mother implements F1, F2 {


    //==================================================================
    // IMPLEMENTATION OF F1.icm1()
    //==================================================================

    /**
     * F1 requires icm1().
     *
     * SON must implement it because SON is a concrete class.
     */
    @Override
    public void icm1() {

        System.out.println("SON icm1()");
    }


    //==================================================================
    // IMPLEMENTATION OF money()
    //==================================================================

    /**
     * This SINGLE method satisfies ALL THREE contracts:
     *
     *      F1.money()
     *      F2.money()
     *      Mother.money()
     *
     * This is the most important concept in this example.
     *
     * Because all three methods have the same signature:
     *
     *      void money()
     *
     * SON only needs ONE implementation.
     */
    @Override
    public void money() {

        System.out.println("Son Method!");
    }
}


/*
===============================================================================
EXPECTED OUTPUT
===============================================================================

SON icm1()
Son Method!


===============================================================================
WHY DOES ONE money() METHOD SATISFY THREE PARENTS?
===============================================================================

Look carefully:

F1:

    void money();


F2:

    void money();


Mother:

    abstract void money();


All three have:

    same method name
    same parameters
    same return type

Therefore SON can provide ONE implementation:

    public void money() {
        System.out.println("Son Method!");
    }


Conceptually:

              Mother
                |
             money()
                |
                |
        -----------------
        |               |
       F1               F2
        |               |
     money()         money()
        \               /
         \             /
          \           /
             SON
              |
           money()


SON's money() satisfies all three contracts.


===============================================================================
IMPORTANT RULE
===============================================================================

A concrete class must implement all abstract methods inherited from:

    1. Parent class
    2. Interfaces


In your example:

Mother requires:

    money()


F1 requires:

    icm1()
    money()


F2 requires:

    money()


SON therefore needs:

    icm1()
    money()


That's exactly what your class provides.


===============================================================================
WHY DOES SON NEED public?
===============================================================================

Interface methods are implicitly:

    public abstract


So:

F1:

    void icm1();

is effectively:

    public abstract void icm1();


Therefore SON must use:

    public void icm1()


and:

    public void money()


You cannot reduce visibility to:

    protected
    default
    private


because that would weaken the public contract.


===============================================================================
WHY @Override?
===============================================================================

You have:

    @Override
    public void money()


@Override tells the compiler:

"This method is implementing/overriding a method declared
by a parent type."


In this case, money() comes from:

    Mother
    F1
    F2


So @Override is especially useful here.


===============================================================================
EXTENDS vs IMPLEMENTS
===============================================================================

Your class:

    class SON extends Mother implements F1, F2


Remember:

    extends
       ↓
    class inheritance


    implements
       ↓
    interface contract


Java allows:

    class SON extends Mother


and:

    class SON implements F1, F2


Together:

    class SON extends Mother implements F1, F2


This is one of the most important Java OOP syntax patterns.


===============================================================================
CAN SON EXTEND TWO CLASSES?
===============================================================================

NO.

This is illegal:

    class SON extends Mother, Father {
    }


Java does NOT support multiple class inheritance.


But this is valid:

    class SON implements F1, F2 {
    }


A class can implement multiple interfaces.


Therefore:

    ONE parent class
           +
    MULTIPLE interfaces


is allowed.


===============================================================================
WHAT IF F1 AND F2 HAVE DIFFERENT METHODS?
===============================================================================

Example:

interface F1 {

    void money();

    void icm1();
}


interface F2 {

    void money();

    void icm2();
}


Then SON would need:

    money()
    icm1()
    icm2()


Because SON must satisfy both contracts.


===============================================================================
WHAT IF THE METHODS HAVE DIFFERENT PARAMETERS?
===============================================================================

This is VERY important.

Suppose:

interface F1 {

    void money();
}


interface F2 {

    void money(int amount);
}


Now these are DIFFERENT methods:

    money()

and:

    money(int amount)


SON must implement both:

    @Override
    public void money() {
    }


    @Override
    public void money(int amount) {
    }


This is method overloading, not the same method contract.


===============================================================================
SAME SIGNATURE = ONE IMPLEMENTATION
===============================================================================

If:

    F1 → money()
    F2 → money()
    Mother → money()


Then:

    SON → one money()


But if:

    F1 → money()
    F2 → money(int amount)


Then:

    SON → two methods


Remember:

    Method name + parameter list
            ↓
       Method signature


Return type alone does NOT differentiate overloaded methods.


===============================================================================
POLYMORPHISM EXAMPLE
===============================================================================

We can use different reference types:

    Mother mother = new SON();

    F1 f1 = new SON();

    F2 f2 = new SON();


Then:

    mother.money();

    f1.money();

    f2.money();


All eventually execute:

    SON.money()


because the actual object is:

    new SON()


Conceptually:

Mother reference
      |
      ↓
    SON object
      |
      ↓
  SON.money()


F1 reference
      |
      ↓
    SON object
      |
      ↓
  SON.money()


F2 reference
      |
      ↓
    SON object
      |
      ↓
  SON.money()


This is runtime polymorphism.


===============================================================================
VERY IMPORTANT SENIOR SDET CONNECTION
===============================================================================

This concept appears constantly in automation frameworks.

For example:

interface Browser {

    void start();

    void close();
}


interface Screenshot {

    void takeScreenshot();
}


abstract class BaseBrowser {

    abstract void configure();
}


Then:

class ChromeBrowser
        extends BaseBrowser
        implements Browser, Screenshot {

    @Override
    public void start() {
        System.out.println("Starting Chrome");
    }

    @Override
    public void close() {
        System.out.println("Closing Chrome");
    }

    @Override
    public void takeScreenshot() {
        System.out.println("Taking screenshot");
    }

    @Override
    void configure() {
        System.out.println("Configuring Chrome");
    }
}


This is the same structure as your example.


===============================================================================
SELENIUM CONNECTION
===============================================================================

You have already seen:

    WebDriver driver = new ChromeDriver();


Think about it like this:

                    WebDriver
                    INTERFACE
                       |
          ---------------------------
          |            |            |
          ↓            ↓            ↓
    ChromeDriver  FirefoxDriver  EdgeDriver


WebDriver defines the contract.

Concrete drivers provide the implementation.


===============================================================================
INTERFACE + BASE PAGE
===============================================================================

A real automation framework can use both:

abstract class BasePage {

    abstract boolean isPageLoaded();

    void commonMethod() {
        // common Selenium functionality
    }
}


interface LoginActions {

    void enterUsername(String username);

    void enterPassword(String password);

    void clickLogin();
}


Then:

class LoginPage
        extends BasePage
        implements LoginActions {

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

    @Override
    boolean isPageLoaded() {
        return true;
    }
}


Now LoginPage gets:

    BasePage
       ↓
    common functionality

plus:

    LoginActions
       ↓
    page-specific contract


This is a very useful framework architecture.


===============================================================================
INTERFACE SEGREGATION — SENIOR SDET CONCEPT
===============================================================================

A Senior SDET should avoid creating one giant interface.

Bad:

interface Everything {

    void login();

    void logout();

    void search();

    void checkout();

    void payment();

    void uploadFile();

    void downloadFile();

    void sendEmail();

    void generateReport();
}


Better:

interface LoginActions {
    void login();
}


interface SearchActions {
    void search();
}


interface CheckoutActions {
    void checkout();
}


interface PaymentActions {
    void payment();
}


This follows the idea of:

    Interface Segregation Principle

Clients should not be forced to depend on methods they do not need.


===============================================================================
INTERVIEW QUESTION #1
===============================================================================

Q:

Can a class extend an abstract class and implement interfaces?

YES.

Example:

class SON extends Mother implements F1, F2


This is completely valid.


===============================================================================
INTERVIEW QUESTION #2
===============================================================================

Q:

If two interfaces contain the same abstract method, does the
implementing class need to implement the method twice?

NO.

One implementation is enough.

Example:

F1:

    void money();


F2:

    void money();


SON:

    public void money() {
    }


One implementation satisfies both.


===============================================================================
INTERVIEW QUESTION #3
===============================================================================

Q:

Can an abstract class and interface contain the same abstract method?

YES.

Your example demonstrates exactly that:

Mother:

    abstract void money();


F1:

    void money();


F2:

    void money();


SON provides one implementation.


===============================================================================
INTERVIEW QUESTION #4
===============================================================================

Q:

Can a class implement multiple interfaces?

YES.

Example:

class SON implements F1, F2


===============================================================================
INTERVIEW QUESTION #5
===============================================================================

Q:

Can a class extend multiple classes?

NO.

Java does not support multiple inheritance of classes.


===============================================================================
INTERVIEW QUESTION #6
===============================================================================

Q:

Why can Java support multiple interfaces but not multiple classes?

Because interfaces primarily define contracts, while multiple class
inheritance can introduce state and implementation ambiguity.

Interfaces provide a cleaner model for multiple contracts.


===============================================================================
INTERVIEW QUESTION #7
===============================================================================

Q:

What happens if two interfaces have default methods with the same
signature?

Then the implementing class generally must resolve the conflict by
overriding the method.

Example:

interface F1 {

    default void money() {
        System.out.println("F1");
    }
}


interface F2 {

    default void money() {
        System.out.println("F2");
    }
}


class SON implements F1, F2 {

    @Override
    public void money() {

        System.out.println("Resolving conflict");
    }
}


This is an important advanced interface topic.


===============================================================================
INTERVIEW QUESTION #8
===============================================================================

Q:

Can an interface extend multiple interfaces?

YES.

Example:

interface F3 extends F1, F2 {
}


This is another form of multiple inheritance.


===============================================================================
SIMPLE MEMORY TRICK
===============================================================================

Remember:

    extends
       ↓
    ONE class


    implements
       ↓
    MANY interfaces


So:

    class SON
        extends Mother
        implements F1, F2


means:

    SON
     ↓
    ONE parent class
     +
    MULTIPLE contracts


===============================================================================
YOUR CODE IN ONE DIAGRAM
===============================================================================

                       Mother
                          |
                          | money()
                          |
                          ↓
                        SON
                       /   \
                      /     \
                     ↓       ↓
                   F1         F2
                   |          |
              icm1()        money()
              money()


SON implements:

    icm1()
    money()


And:

    money()

satisfies:

    Mother.money()
    F1.money()
    F2.money()


===============================================================================
SENIOR SDET TAKEAWAY
===============================================================================

The real lesson is not just:

    "Interfaces can have duplicate methods."

The bigger lesson is:

    ONE CLASS
       ↓
    can inherit from ONE class
       ↓
    and implement MULTIPLE contracts
       ↓
    while providing one implementation
       ↓
    when the method signatures are the same.


This is the foundation for:

    Polymorphism
        ↓
    Loose Coupling
        ↓
    Interface-based design
        ↓
    SOLID principles
        ↓
    Factory Pattern
        ↓
    Dependency Injection
        ↓
    Scalable Automation Frameworks


===============================================================================
END OF Lab188_Interface_P2
===============================================================================
*/