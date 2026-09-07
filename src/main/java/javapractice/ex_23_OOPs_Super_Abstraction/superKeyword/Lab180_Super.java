package javapractice.ex_23_OOPs_Super_Abstraction.superKeyword;

/**
 * ============================================================================
 * Lab180_Super
 * ============================================================================
 *
 * TOPIC:
 *      super keyword in Java
 *
 * CONCEPTS COVERED:
 *      1. super keyword
 *      2. Parent class
 *      3. Child class
 *      4. Parent constructor
 *      5. Child constructor
 *      6. Calling parameterized parent constructor
 *      7. Constructor chaining
 *      8. Implicit super()
 *      9. Explicit super()
 *     10. Parent methods
 *     11. Selenium BaseTest / BasePage usage
 *
 * JAVA VERSION:
 *      Java 17
 *
 * ============================================================================
 *
 * SIMPLE DEFINITION:
 *
 *      super
 *        ↓
 *      Refers to the immediate parent class
 *
 * It is commonly used for:
 *
 *      1. Calling parent constructor
 *      2. Calling parent method
 *      3. Accessing parent variable
 *
 * ============================================================================
 */

public class Lab180_Super {

    //======================================================================
    // MAIN METHOD
    //======================================================================

    /**
     * Program execution starts here.
     *
     * Execution flow:
     *
     * main()
     *    ↓
     * new TestCase()
     *    ↓
     * TestCase constructor
     *    ↓
     * super("chrome")
     *    ↓
     * BaseClass(String browser)
     *    ↓
     * return to TestCase constructor
     *    ↓
     * "DC-Child"
     */
    public static void main(String[] args) {

        // Create an object of child class TestCase.
        //
        // This automatically triggers constructor chaining.
        TestCase t1 = new TestCase();
    }
}


//======================================================================
// PARENT CLASS
//======================================================================

/**
 * BaseClass is the PARENT class.
 *
 * TestCase will inherit from BaseClass.
 *
 * Relationship:
 *
 *      BaseClass
 *          ↑
 *          |
 *       TestCase
 */
class BaseClass {

    //==================================================================
    // INSTANCE VARIABLES
    //==================================================================

    /**
     * private variable.
     *
     * It belongs to BaseClass.
     *
     * Because it is private, child classes cannot directly access it.
     */
    private int aa;


    /**
     * Browser information.
     *
     * Also private.
     *
     * Access is provided through getter/setter methods.
     */
    private String browser;


    //==================================================================
    // GETTER
    //==================================================================

    /**
     * Returns the browser value.
     *
     * @return browser name
     */
    public String getBrowser() {

        return browser;
    }


    //==================================================================
    // SETTER
    //==================================================================

    /**
     * Sets the browser value.
     *
     * @param browser browser name
     */
    public void setBrowser(String browser) {

        this.browser = browser;
    }


    //==================================================================
    // PARENT DEFAULT CONSTRUCTOR
    //==================================================================

    /**
     * Parent Default Constructor.
     *
     * This constructor takes no arguments.
     *
     * Example:
     *
     *      new BaseClass();
     */
    BaseClass() {

        System.out.println("DC- Parent");
    }


    //==================================================================
    // PARENT PARAMETERIZED CONSTRUCTOR
    //==================================================================

    /**
     * Parent Parameterized Constructor.
     *
     * This constructor accepts browser name.
     *
     * Example:
     *
     *      new BaseClass("chrome");
     */
    BaseClass(String browser) {

        this.browser = browser;

        System.out.println("PC- Parent");
    }


    //==================================================================
    // PARENT METHOD
    //==================================================================

    /**
     * Opens a browser.
     *
     * This method belongs to BaseClass.
     *
     * Child classes can inherit and use this method.
     */
    void openBrowser(String browserName) {

        System.out.println("Open Browser!! -> " + browserName);
    }


    //==================================================================
    // PARENT METHOD
    //==================================================================

    /**
     * Closes the browser.
     */
    void closeBrowser() {

        System.out.println("Close Browser!!");
    }
}


//======================================================================
// CHILD CLASS
//======================================================================

/**
 * TestCase is the CHILD class.
 *
 * Syntax:
 *
 *      class TestCase extends BaseClass
 *
 * This means:
 *
 *      TestCase IS-A BaseClass
 *
 * TestCase inherits accessible members from BaseClass.
 */
class TestCase extends BaseClass {

    //==================================================================
    // CHILD METHOD
    //==================================================================

    /**
     * Test method.
     */
    void test() {

        System.out.println("Executing Test");
    }


    //==================================================================
    // CHILD VARIABLE
    //==================================================================

    /**
     * Instance variable belonging to TestCase.
     */
    String a;


    //==================================================================
    // CHILD CONSTRUCTOR
    //==================================================================

    /**
     * Child Default Constructor.
     *
     * Important:
     *
     *      super("chrome");
     *
     * explicitly calls the parameterized constructor of BaseClass.
     */
    TestCase() {

        //==============================================================
        // SUPER KEYWORD
        //==============================================================

        /**
         * super("chrome") means:
         *
         * "Call the parameterized constructor of my immediate parent."
         *
         * Parent class:
         *
         *      BaseClass
         *
         * Matching constructor:
         *
         *      BaseClass(String browser)
         */
        super("chrome");


        // This executes AFTER the parent constructor finishes.
        System.out.println("DC-Child");
    }
}


/*
===============================================================================
EXPECTED OUTPUT
===============================================================================

PC- Parent
DC-Child


===============================================================================
WHY IS "DC- Parent" NOT PRINTED?
===============================================================================

This is a very important question.

BaseClass has TWO constructors:

    BaseClass()
    BaseClass(String browser)


But TestCase explicitly says:

    super("chrome");


Therefore Java calls:

    BaseClass(String browser)


NOT:

    BaseClass()


So output is:

    PC- Parent
    DC-Child


===============================================================================
CONSTRUCTOR CHAINING
===============================================================================

When we execute:

    TestCase t1 = new TestCase();


Java does NOT simply execute the TestCase constructor immediately.

The flow is:

    new TestCase()
          ↓
    TestCase constructor
          ↓
    super("chrome")
          ↓
    BaseClass(String browser)
          ↓
    "PC- Parent"
          ↓
    return to TestCase constructor
          ↓
    "DC-Child"


So:

    Parent constructor
          ↓
    Child constructor


This is called:

    CONSTRUCTOR CHAINING


===============================================================================
WHY MUST PARENT CONSTRUCTOR EXECUTE FIRST?
===============================================================================

Because the child object is built on top of the parent part.

Conceptually:

             TestCase Object
          ---------------------
          |   BaseClass part  |
          |                   |
          | browser = chrome  |
          ---------------------
          |   TestCase part   |
          |                   |
          | a                 |
          ---------------------


Java initializes the parent portion before completing the child portion.


===============================================================================
WHAT DOES super MEAN?
===============================================================================

super refers to the immediate parent class.


If:

    class A
    class B extends A
    class C extends B


Then from C:

    super

refers to:

    B


NOT A.


Example:

    A
    ↑
    B
    ↑
    C


Inside C:

    super → B


Inside B:

    super → A


===============================================================================
THREE MAJOR USES OF super
===============================================================================

There are three important uses:

    1. super()
    2. super.method()
    3. super.variable


Let's understand all three.


===============================================================================
1. super() — CALL PARENT CONSTRUCTOR
===============================================================================

Your code:

    super("chrome");


calls:

    BaseClass(String browser)


Another example:

    super();


calls:

    BaseClass()


If you don't explicitly write a constructor call,
Java may insert:

    super();


automatically, provided the parent has an accessible no-argument
constructor.


===============================================================================
2. super.method() — CALL PARENT METHOD
===============================================================================

Suppose BaseClass has:

    void openBrowser() {
        System.out.println("Parent browser");
    }


And TestCase has:

    void openBrowser() {
        System.out.println("Child browser");
    }


Now:

    openBrowser();


calls the child version.

But:

    super.openBrowser();


explicitly calls the parent version.


Example:

class BaseClass {

    void openBrowser() {
        System.out.println("Parent");
    }
}


class TestCase extends BaseClass {

    @Override
    void openBrowser() {

        System.out.println("Child");

        super.openBrowser();
    }
}


Output:

    Child
    Parent


This is useful when the child wants to extend parent behavior rather
than completely replace it.


===============================================================================
3. super.variable — ACCESS PARENT VARIABLE
===============================================================================

Suppose:

class BaseClass {

    String browser = "Parent Chrome";
}


class TestCase extends BaseClass {

    String browser = "Child Chrome";

    void display() {

        System.out.println(browser);

        System.out.println(super.browser);
    }
}


Output:

    Child Chrome
    Parent Chrome


Why?

    browser
       ↓
    current class variable


    super.browser
       ↓
    parent class variable


===============================================================================
super vs this
===============================================================================

This is extremely important.

    this
      ↓
    current object/current class


    super
      ↓
    immediate parent class


Think:

    this
      ↓
    ME


    super
      ↓
    MY PARENT


Example:

    this.browser

means:

    "my browser"


While:

    super.browser

means:

    "parent's browser"


===============================================================================
this() vs super()
===============================================================================

Another important interview topic.

    this()
      ↓
    calls another constructor
    in the SAME class


    super()
      ↓
    calls constructor
    in the PARENT class


Example:

class TestCase {

    TestCase() {
        this("chrome");
    }

    TestCase(String browser) {
    }
}


Here:

    this("chrome")

calls another constructor of TestCase.


But:

    super("chrome")

calls the parent constructor.


===============================================================================
IMPORTANT CONSTRUCTOR RULE
===============================================================================

A constructor call using:

    this()

or:

    super()


must be the FIRST statement in the constructor.


This is valid:

TestCase() {

    super("chrome");

    System.out.println("Child");
}


This is invalid:

TestCase() {

    System.out.println("Child");

    super("chrome");
}


Because super() must be first.


===============================================================================
CAN WE USE BOTH this() AND super()?
===============================================================================

Not directly in the SAME constructor.

This is invalid:

TestCase() {

    this("chrome");

    super();
}


Why?

Both must be the first statement.


But constructor chaining can eventually reach the parent.

Example:

TestCase() {

    this("chrome");
}


TestCase(String browser) {

    super(browser);
}


Flow:

TestCase()
    ↓
this("chrome")
    ↓
TestCase(String)
    ↓
super(browser)
    ↓
BaseClass(String)


===============================================================================
DEFAULT super() — VERY IMPORTANT
===============================================================================

Suppose:

class Parent {

    Parent() {
        System.out.println("Parent");
    }
}


class Child extends Parent {

    Child() {
        System.out.println("Child");
    }
}


You did NOT write:

    super();


But Java effectively adds:

    Child() {

        super();

        System.out.println("Child");
    }


Therefore output:

    Parent
    Child


This is called an:

    IMPLICIT super()


===============================================================================
BUT YOUR CODE IS DIFFERENT
===============================================================================

You explicitly wrote:

    super("chrome");


Therefore Java does NOT automatically add:

    super();


Instead it calls:

    BaseClass(String browser)


So:

    PC- Parent


is printed.


===============================================================================
IMPORTANT ERROR SCENARIO
===============================================================================

Suppose BaseClass had ONLY:

    BaseClass(String browser) {
    }


and did NOT have:

    BaseClass() {
    }


Then this child:

class TestCase extends BaseClass {

    TestCase() {
    }
}


would fail to compile.

Why?

Because Java tries to insert:

    super();


But the parent has no no-argument constructor.


Therefore you would need:

    TestCase() {

        super("chrome");
    }


This is a very common constructor interview question.


===============================================================================
REAL-TIME SELENIUM CONNECTION
===============================================================================

This concept is extremely important in your automation framework.

Imagine:

abstract class BaseTest {

    protected WebDriver driver;

    BaseTest(String browser) {

        // Browser setup
    }
}


Then:

class LoginTest extends BaseTest {

    LoginTest() {

        super("chrome");
    }
}


The child test class passes configuration to the parent framework class.


Conceptually:

             BaseTest
                ↑
                |
            LoginTest
                |
                ↓
          super("chrome")


This is exactly the kind of constructor chaining you see in
real automation frameworks.


===============================================================================
REAL-TIME PAGE OBJECT EXAMPLE
===============================================================================

Suppose:

class BasePage {

    protected WebDriver driver;

    BasePage(WebDriver driver) {

        this.driver = driver;
    }
}


Then:

class LoginPage extends BasePage {

    LoginPage(WebDriver driver) {

        super(driver);
    }
}


Execution:

    LoginPage(driver)
          ↓
    super(driver)
          ↓
    BasePage(driver)
          ↓
    this.driver = driver


Now LoginPage has access to the WebDriver initialized by BasePage.


This is a very common Page Object Model pattern.


===============================================================================
YOUR FRAMEWORK ARCHITECTURE
===============================================================================

In your Selenium framework, you can think about:

             BaseTest
                ↑
                |
          LoginPageTest
          CheckoutTest
          SearchTest


And:

             BasePage
                ↑
                |
          LoginPage
          HomePage
          CheckoutPage


The parent classes contain common functionality.

Child classes reuse that functionality through inheritance.


===============================================================================
SUPER + PAGE OBJECT MODEL
===============================================================================

Example:

public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {

        this.driver = driver;
    }
}


Then:

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }
}


Why use super(driver)?

Because BasePage owns the initialization:

    this.driver = driver;


LoginPage simply passes the dependency upward.


This gives:

    BasePage
       ↓
    Common WebDriver setup
       ↓
    LoginPage
       ↓
    Login-specific functionality


===============================================================================
SUPER + METHOD OVERRIDING
===============================================================================

Another common framework example:

class BasePage {

    void waitForPageLoad() {

        System.out.println("Common wait");
    }
}


class LoginPage extends BasePage {

    @Override
    void waitForPageLoad() {

        super.waitForPageLoad();

        System.out.println("Login page specific wait");
    }
}


This is powerful because the child can:

    reuse parent behavior
        +
    add child-specific behavior


===============================================================================
SENIOR SDET DESIGN PRINCIPLE
===============================================================================

Do not use inheritance just because:

    "I can use extends."


Use inheritance when there is a genuine:

    IS-A relationship


Example:

    LoginPage IS-A BasePage

is reasonable.


But:

    Database IS-A LoginPage

doesn't make sense.


For framework design, prefer inheritance for genuine common behavior
and composition/dependency injection when the relationship is
HAS-A.


===============================================================================
IS-A vs HAS-A
===============================================================================

IS-A:

    LoginPage extends BasePage


means:

    LoginPage IS-A BasePage


HAS-A:

    LoginPage has a WebDriver


means:

    LoginPage HAS-A WebDriver


This distinction becomes very important when designing scalable
automation frameworks.


===============================================================================
COMMON INTERVIEW QUESTIONS
===============================================================================

Q1. What is super?

Answer:

super is a keyword used to refer to the immediate parent class.


Q2. What are the uses of super?

Answer:

    super()
    super.method()
    super.variable


Q3. What does super() do?

Answer:

It calls the constructor of the immediate parent class.


Q4. Can super() be anywhere in the constructor?

No.

It must be the first statement.


Q5. What happens if we don't write super()?

Java implicitly inserts a no-argument super() if applicable.


Q6. Can we call a parameterized parent constructor?

Yes.

Example:

    super("chrome");


Q7. Can we use this() and super() together in one constructor?

Not directly, because both must be the first statement.


Q8. What is the difference between this() and super()?

    this()
       ↓
    same class constructor


    super()
       ↓
    parent class constructor


Q9. Can super access private parent variables directly?

No.

Example:

private String browser;


The child cannot directly do:

super.browser;


Access should be provided through methods such as:

getBrowser()


Q10. Is super an object?

No.

It is a Java keyword used to refer to the immediate superclass context.


===============================================================================
BEST PRACTICES
===============================================================================

1. Use super() when constructor chaining is required.

2. Keep common initialization in Base classes when inheritance is
   appropriate.

3. Use super.method() when you intentionally want parent behavior.

4. Use @Override when overriding parent methods.

5. Do not use inheritance simply to reuse a few methods.

6. Prefer composition/dependency injection when there is a HAS-A
   relationship.

7. Keep BasePage/BaseTest focused on genuinely common behavior.


===============================================================================
TIME COMPLEXITY
===============================================================================

Calling a constructor or method is generally:

    O(1)


The important part here is not algorithmic complexity.

The important concept is:

    constructor chaining
    inheritance
    initialization order


===============================================================================
FINAL SENIOR SDET MENTAL MODEL
===============================================================================

When you see:

    class LoginPage extends BasePage {

        LoginPage(WebDriver driver) {

            super(driver);
        }
    }


Think:

    LoginPage
       ↓
    extends BasePage
       ↓
    BasePage constructor must initialize first
       ↓
    super(driver)
       ↓
    BasePage(driver)
       ↓
    this.driver = driver
       ↓
    LoginPage constructor continues


And when you see:

    super("chrome");


immediately think:

    "Call the matching constructor
     of my immediate parent class."


===============================================================================
END OF Lab180_Super
===============================================================================

 */