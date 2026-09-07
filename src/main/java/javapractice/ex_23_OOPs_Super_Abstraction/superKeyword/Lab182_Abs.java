package javapractice.ex_23_OOPs_Super_Abstraction.superKeyword;

/**
 * ============================================================================
 * Lab182_Abs
 * ============================================================================
 *
 * TOPIC:
 *      super keyword + Inheritance + Overloading + Overriding
 *
 * CONCEPTS COVERED:
 *
 *      1. Inheritance
 *      2. Parent class
 *      3. Child class
 *      4. Constructor overloading
 *      5. Constructor chaining
 *      6. Method overloading
 *      7. Method overriding
 *      8. super()
 *      9. super.method()
 *     10. this.method()
 *     11. Variable hiding
 *     12. Runtime polymorphism
 *
 * ============================================================================
 *
 * IMPORTANT:
 *
 * This class is called Lab182_Abs in the original code, but there is
 * no abstract class or abstract method here.
 *
 * Therefore, the main focus is:
 *
 *      Inheritance
 *          +
 *      Constructors
 *          +
 *      Overloading
 *          +
 *      Overriding
 *          +
 *      super
 *
 * ============================================================================
 */

public class Lab182_Abs {

    //======================================================================
    // MAIN METHOD
    //======================================================================

    /**
     * main() is the starting point of Java program execution.
     */
    public static void main(String[] args) {

        //==============================================================
        // CREATE CAR OBJECT
        //==============================================================

        /*
         * Car has a constructor:
         *
         *      Car()
         *
         * Inside Car():
         *
         *      super(100);
         *
         * Therefore the parameterized constructor of Vehicle will
         * execute first.
         */

        Car car = new Car();


        //==============================================================
        // CALL OVERRIDDEN METHOD
        //==============================================================

        /*
         * drive() is overridden in Car.
         *
         * Therefore:
         *
         *      car.drive()
         *
         * executes Car's drive() method.
         */

        car.drive();
    }
}


//======================================================================
// PARENT CLASS
//======================================================================

/**
 * Vehicle is the PARENT class.
 *
 * Car extends Vehicle.
 *
 * Relationship:
 *
 *          Vehicle
 *             ↑
 *             |
 *            Car
 *
 * Car IS-A Vehicle.
 */
class Vehicle {

    //==================================================================
    // INSTANCE VARIABLE
    //==================================================================

    /**
     * Parent class instance variable.
     *
     * This variable belongs to Vehicle.
     */
    public int maxSpeed = 180;


    //==================================================================
    // DEFAULT CONSTRUCTOR
    //==================================================================

    /**
     * Default constructor.
     *
     * No arguments.
     */
    Vehicle() {

        System.out.println("Default Const");
    }


    //==================================================================
    // PARAMETERIZED CONSTRUCTOR
    //==================================================================

    /**
     * Parameterized constructor.
     *
     * Accepts one integer.
     */
    Vehicle(int a) {

        System.out.println("Param Con");
    }


    //==================================================================
    // PARAMETERIZED CONSTRUCTOR - TWO ARGUMENTS
    //==================================================================

    /**
     * Another parameterized constructor.
     *
     * Accepts two integers.
     */
    Vehicle(int a, int b) {

        System.out.println("Param Con");
    }


    //==================================================================
    // METHOD OVERLOADING
    //==================================================================

    /**
     * Method overloading means:
     *
     *      SAME method name
     *      DIFFERENT parameter list
     *
     * message()
     *
     * and
     *
     * message(int a)
     *
     * are overloaded methods.
     */
    void message() {

        System.out.println("No Return, No Argument");
    }


    /**
     * Overloaded version of message().
     *
     * This method accepts one integer.
     */
    void message(int a) {

        System.out.println("PC - argument");
    }


    //==================================================================
    // PARENT METHOD
    //==================================================================

    /**
     * drive() belongs to Vehicle.
     *
     * Car will override this method.
     */
    void drive() {

        System.out.println("Vehicle Parent");
    }


    //==================================================================
    // PARENT METHOD
    //==================================================================

    /**
     * Another parent method.
     *
     * Car does not override this method.
     *
     * Therefore Car inherits it.
     */
    void noTest() {

        System.out.println("Empty!");
    }
}


//======================================================================
// CHILD CLASS
//======================================================================

/**
 * Car extends Vehicle.
 *
 * Therefore Car inherits accessible members of Vehicle.
 */
class Car extends Vehicle {

    //==================================================================
    // CHILD VARIABLE
    //==================================================================

    /**
     * Car declares another maxSpeed variable.
     *
     * Notice:
     *
     * Vehicle:
     *
     *      public int maxSpeed = 180;
     *
     * Car:
     *
     *      private int maxSpeed = 281;
     *
     * These are TWO different variables.
     *
     * The child variable HIDES the parent variable.
     */
    private int maxSpeed = 281;


    //==================================================================
    // CHILD DEFAULT CONSTRUCTOR
    //==================================================================

    /**
     * Car default constructor.
     */
    Car() {

        /*
         * super(100) explicitly calls:
         *
         *      Vehicle(int a)
         *
         * because the parent has a constructor that accepts one int.
         *
         * IMPORTANT:
         *
         * super(...) MUST be the first statement in a constructor.
         */

        super(100);
    }


    //==================================================================
    // CHILD PARAMETERIZED CONSTRUCTOR
    //======================================================================

    /**
     * Car constructor with one parameter.
     */
    Car(int a) {

        /*
         * There is no explicit super() here.
         *
         * Therefore Java attempts to insert:
         *
         *      super();
         *
         * automatically as the first statement.
         *
         * Since Vehicle has:
         *
         *      Vehicle()
         *
         * this works correctly.
         */

        System.out.println("PC Car");
    }


    //==================================================================
    // CHILD METHOD
    //======================================================================

    /**
     * test() belongs to Car.
     */
    void test() {

        System.out.println("Car test()");
    }


    //==================================================================
    // METHOD OVERRIDING
    //======================================================================

    /**
     * Car overrides Vehicle.drive().
     *
     * Parent:
     *
     *      void drive()
     *
     * Child:
     *
     *      void drive()
     *
     * Same method signature.
     *
     * Therefore this is METHOD OVERRIDING.
     */
    @Override
    void drive() {

        //==============================================================
        // CALL PARENT METHOD
        //==============================================================

        /*
         * super.drive()
         *
         * explicitly calls the parent implementation:
         *
         *      Vehicle.drive()
         */

        super.drive();


        //==============================================================
        // CALL CURRENT CLASS METHOD
        //==============================================================

        /*
         * this.test()
         *
         * means:
         *
         *      Call test() belonging to the current object.
         *
         * Since this object is a Car:
         *
         *      Car.test()
         */

        this.test();


        //==============================================================
        // CALL ANOTHER PARENT METHOD
        //==============================================================

        /*
         * noTest() belongs to Vehicle.
         *
         * Car inherits it.
         *
         * We explicitly call the parent version using:
         *
         *      super.noTest()
         */

        super.noTest();
    }
}


/*
===============================================================================
EXPECTED OUTPUT
===============================================================================

Param Con
Vehicle Parent
Car test()
Empty!


===============================================================================
WHY?
===============================================================================

Execution starts:

    main()
      ↓
    new Car()
      ↓
    Car()
      ↓
    super(100)
      ↓
    Vehicle(int a)
      ↓
    "Param Con"
      ↓
    back to Car()
      ↓
    object created
      ↓
    car.drive()
      ↓
    Car.drive()
      ↓
    super.drive()
      ↓
    Vehicle.drive()
      ↓
    this.test()
      ↓
    Car.test()
      ↓
    super.noTest()
      ↓
    Vehicle.noTest()


===============================================================================
CONSTRUCTOR CHAINING
===============================================================================

When you write:

    Car car = new Car();


Java starts creating a Car object.

Car constructor:

    Car() {

        super(100);
    }


The:

    super(100)

calls:

    Vehicle(int a)


Therefore:

    Car()
       ↓
    super(100)
       ↓
    Vehicle(int a)
       ↓
    Param Con


The parent constructor executes BEFORE the child constructor completes.


===============================================================================
WHY DOES super(100) CALL Vehicle(int a)?
===============================================================================

Because Java looks for a matching constructor.

Parent has:

    Vehicle()
    Vehicle(int a)
    Vehicle(int a, int b)


You wrote:

    super(100);


Java finds:

    Vehicle(int a)


because one integer argument matches.


===============================================================================
WHAT IF WE WRITE super()?
===============================================================================

If Car contains:

    Car() {

        super();
    }


then Java calls:

    Vehicle()


Output:

    Default Const


So:

    super()
        ↓
    Vehicle()


and:

    super(100)
        ↓
    Vehicle(int a)


and:

    super(100, 200)
        ↓
    Vehicle(int a, int b)


===============================================================================
METHOD OVERLOADING
===============================================================================

Your Vehicle class contains:

    void message()

and:

    void message(int a)


Same method name:

    message

Different parameter list:

    ()
    (int)


Therefore:

    METHOD OVERLOADING


Example:

    Vehicle vehicle = new Vehicle();

    vehicle.message();

    vehicle.message(10);


The compiler determines which method to call based on the arguments.


===============================================================================
OVERLOADING = COMPILE TIME
===============================================================================

Method overloading is generally resolved at:

    COMPILE TIME


Example:

    message()
       ↓
    no arguments


    message(10)
       ↓
    one int argument


The compiler knows which method is required.


===============================================================================
METHOD OVERRIDING
===============================================================================

Vehicle:

    void drive() {
        System.out.println("Vehicle Parent");
    }


Car:

    @Override
    void drive() {
        ...
    }


Same:

    method name
    parameters
    compatible return type


Therefore:

    METHOD OVERRIDING


===============================================================================
OVERRIDING = RUNTIME POLYMORPHISM
===============================================================================

Example:

    Vehicle vehicle = new Car();

    vehicle.drive();


Even though reference type is:

    Vehicle


actual object is:

    Car


Therefore Java executes:

    Car.drive()


This is:

    Runtime Polymorphism


===============================================================================
OVERLOADING vs OVERRIDING
===============================================================================

+----------------------+--------------------------+
| Overloading          | Overriding              |
+----------------------+--------------------------+
| Same method name     | Same method signature   |
| Different parameters | Same parameters         |
| Usually same class   | Parent + child          |
| Compile time         | Runtime                 |
| Static polymorphism  | Runtime polymorphism    |
+----------------------+--------------------------+


Example OVERLOADING:

    message()
    message(int a)


Example OVERRIDING:

    Vehicle.drive()
    Car.drive()


===============================================================================
super.drive()
===============================================================================

Your code:

    super.drive();


means:

    "Execute the drive() implementation from my immediate parent."


Parent:

    Vehicle.drive()


Output:

    Vehicle Parent


Even though Car has overridden drive().


===============================================================================
this.test()
===============================================================================

Your code:

    this.test();


means:

    "Call test() using the current object."


Current object:

    Car


Therefore:

    Car.test()


executes.


===============================================================================
super.noTest()
===============================================================================

Your code:

    super.noTest();


means:

    "Call noTest() from my parent class."


Vehicle contains:

    void noTest() {
        System.out.println("Empty!");
    }


Therefore:

    Empty!


is printed.


===============================================================================
super vs this
===============================================================================

VERY IMPORTANT.


super:

    super
      ↓
    immediate parent


this:

    this
      ↓
    current object


Example:

    super.drive();

means:

    Parent's drive()


while:

    this.test();

means:

    Current object's test()


Remember:

    this  → ME
    super → MY PARENT


===============================================================================
VARIABLE HIDING
===============================================================================

Your code contains:

Vehicle:

    public int maxSpeed = 180;


Car:

    private int maxSpeed = 281;


This does NOT mean Car changed Vehicle's variable.

There are two variables:

    Vehicle.maxSpeed = 180

    Car.maxSpeed = 281


The child variable is HIDING the parent variable.


===============================================================================
IMPORTANT:
===============================================================================

Your Car variable:

    private int maxSpeed = 281;


cannot be directly accessed outside Car because it is private.


Inside Car, you can access:

    maxSpeed


or:

    this.maxSpeed


The parent variable can be accessed if visibility allows:

    super.maxSpeed


Example:

class Car extends Vehicle {

    private int maxSpeed = 281;

    void displaySpeed() {

        System.out.println(this.maxSpeed);

        System.out.println(super.maxSpeed);
    }
}


Output:

    281
    180


This is a very important distinction.


===============================================================================
VARIABLE HIDING vs METHOD OVERRIDING
===============================================================================

Variables are NOT overridden.

Methods can be overridden.


So:

    maxSpeed
        ↓
    variable hiding


while:

    drive()
        ↓
    method overriding


This is a common interview question.


===============================================================================
IMPORTANT CONSTRUCTOR RULE
===============================================================================

Your:

    Car(int a) {

        System.out.println("PC Car");
    }


does NOT explicitly contain:

    super();


But Java implicitly inserts:

    Car(int a) {

        super();

        System.out.println("PC Car");
    }


because Vehicle has:

    Vehicle()


Therefore it works.


===============================================================================
WHAT IF VEHICLE DID NOT HAVE DEFAULT CONSTRUCTOR?
===============================================================================

Suppose Vehicle had only:

    Vehicle(int a) {
    }


and no:

    Vehicle()


Then:

    Car(int a) {

        System.out.println("PC Car");
    }


would fail to compile.


Why?

Because Java would try:

    super();


but Vehicle doesn't have a no-argument constructor.


You would need:

    Car(int a) {

        super(a);

        System.out.println("PC Car");
    }


===============================================================================
REAL-TIME SELENIUM CONNECTION
===============================================================================

This concept is extremely important for your framework.


Consider:

public class BasePage {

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


What is happening?

    LoginPage(driver)
          ↓
    super(driver)
          ↓
    BasePage(driver)
          ↓
    this.driver = driver


The child page passes the WebDriver to the parent page.


===============================================================================
YOUR PAGE OBJECT ARCHITECTURE
===============================================================================

You can think of your framework like this:

                    BasePage
                       ↑
                       |
          ---------------------------
          |            |            |
          ↓            ↓            ↓
      LoginPage     HomePage    CheckoutPage


BasePage can contain:

    WebDriver
    WebDriverWait
    common click()
    common type()
    common wait()
    common screenshot()


Child pages can contain:

    LoginPage → login functionality
    HomePage → home functionality
    CheckoutPage → checkout functionality


And constructors can use:

    super(driver)


to initialize the common parent state.


===============================================================================
REAL-TIME BASE TEST EXAMPLE
===============================================================================

Example:

public class BaseTest {

    protected WebDriver driver;

    public BaseTest(WebDriver driver) {

        this.driver = driver;
    }
}


Then:

public class LoginTest extends BaseTest {

    public LoginTest(WebDriver driver) {

        super(driver);
    }
}


Again:

    LoginTest
        ↓
    super(driver)
        ↓
    BaseTest
        ↓
    driver initialized


This is the same concept you are learning here.


===============================================================================
super.method() IN AUTOMATION
===============================================================================

Suppose:

class BasePage {

    void waitForPageLoad() {

        System.out.println("Common wait");
    }
}


class LoginPage extends BasePage {

    @Override
    void waitForPageLoad() {

        super.waitForPageLoad();

        System.out.println("Login specific wait");
    }
}


The child reuses the parent's behavior and adds its own behavior.


Flow:

    LoginPage.waitForPageLoad()
              ↓
       super.waitForPageLoad()
              ↓
       Common wait
              ↓
       Login specific wait


This is a very practical use of method overriding + super.


===============================================================================
IS-A RELATIONSHIP
===============================================================================

Your code:

    class Car extends Vehicle


means:

    Car IS-A Vehicle


This makes inheritance logically valid.


In automation:

    LoginPage IS-A BasePage


can be reasonable if BasePage represents the common page abstraction.


===============================================================================
COMMON INTERVIEW QUESTIONS
===============================================================================

Q1. What is super?

Answer:

super is a Java keyword used to refer to the immediate parent class.


Q2. What are the three major uses of super?

Answer:

    super()
    super.method()
    super.variable


Q3. What does super(100) do?

Answer:

It calls the matching parameterized constructor of the immediate
parent class.


Q4. Can super() be written anywhere?

No.

It must be the first statement in a constructor.


Q5. What happens if super() is not explicitly written?

Java may insert an implicit no-argument super().


Q6. What is method overloading?

Same method name with different parameter lists.


Q7. What is method overriding?

A child class provides its own implementation of an inherited method
with the same method signature.


Q8. Is overloading compile-time or runtime?

Compile-time polymorphism.


Q9. Is overriding compile-time or runtime?

Runtime polymorphism.


Q10. Can variables be overridden?

No.

Variables can be hidden.


===============================================================================
SENIOR SDET INTERVIEW QUESTION
===============================================================================

Q:

Why do we commonly use:

    WebDriver driver = new ChromeDriver();


instead of:

    ChromeDriver driver = new ChromeDriver();


Answer:

WebDriver is an interface/abstraction.

The framework depends on the WebDriver contract rather than a
specific implementation.

Similarly, parent classes such as BasePage/BaseTest can provide
common framework behavior while child classes provide specialized
behavior.


===============================================================================
BEST PRACTICES
===============================================================================

1. Use @Override when overriding methods.

2. Use super() when explicit parent constructor initialization is
   required.

3. Use super.method() when you intentionally want parent behavior.

4. Use this.method() when you want the current object's behavior.

5. Do not confuse variable hiding with method overriding.

6. Use inheritance only when there is a genuine IS-A relationship.

7. Keep BasePage/BaseTest focused on common behavior.

8. Prefer composition/dependency injection when the relationship is
   HAS-A rather than IS-A.


===============================================================================
FINAL CONCEPT MAP
===============================================================================

                    Vehicle
                       |
        -------------------------------
        |              |              |
   Constructor      message()       drive()
        |          message(int)        |
        |          OVERLOADING         |
        |                              |
        ↓                              ↓
      Car                         OVERRIDING
        |
        +---- super(100)
        |        ↓
        |    Vehicle(int)
        |
        +---- super.drive()
        |        ↓
        |    Vehicle.drive()
        |
        +---- this.test()
        |        ↓
        |    Car.test()
        |
        +---- super.noTest()
                 ↓
             Vehicle.noTest()


===============================================================================
SENIOR SDET MENTAL MODEL
===============================================================================

When you see:

    class Child extends Parent


Think:

    Child
      ↓
    inherits from Parent


When you see:

    super(...)


Think:

    "Go to my immediate parent."


When you see:

    this...


Think:

    "Current object."


When you see:

    same method + different parameters


Think:

    OVERLOADING


When you see:

    parent method + child same signature


Think:

    OVERRIDING


When you see:

    parent constructor → child constructor


Think:

    CONSTRUCTOR CHAINING


===============================================================================
END OF Lab182_Abs
===============================================================================
*/
