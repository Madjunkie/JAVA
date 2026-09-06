package ex_23_OOPs_Super_Abstraction.abstraction;

/**
 * ============================================================================
 * Lab191_Interface_Variables
 * ============================================================================
 *
 * TOPIC:
 *      Interface Variables
 *
 * CONCEPTS COVERED:
 *      1. Variables inside an interface
 *      2. public static final
 *      3. Interface constants
 *      4. Accessing interface variables
 *      5. Difference between interface variable and class variable
 *      6. Interface implementation
 *      7. Why interface cannot implement another interface
 *      8. Interface inheritance using extends
 *      9. Real-time SDET usage
 *
 * JAVA VERSION:
 *      Java 17
 *
 * ============================================================================
 *
 * MOST IMPORTANT RULE
 * ============================================================================
 *
 * Every variable declared inside an interface is automatically:
 *
 *      public static final
 *
 * Therefore:
 *
 *      int a = 10;
 *
 * is actually:
 *
 *      public static final int a = 10;
 *
 *
 * And:
 *
 *      String notes = "JAVA";
 *
 * is actually:
 *
 *      public static final String notes = "JAVA";
 *
 *
 * Think:
 *
 *      interface variable
 *            ↓
 *      public
 *            ↓
 *      static
 *            ↓
 *      final
 *            ↓
 *      CONSTANT
 *
 * ============================================================================
 */

public class Lab191_Interface_Variables {

    //======================================================================
    // MAIN METHOD
    //======================================================================

    /**
     * Program execution starts from main().
     */
    public static void main(String[] args) {

        // Create Dutta object.
        Dutta dutta = new Dutta();

        // Call Dutta's display() method.
        dutta.display();


        // Create Somya object.
        Somya somya = new Somya();

        // Call Somya's display() method.
        somya.display();
    }
}


//======================================================================
// PRAMOD INTERFACE
//======================================================================

/**
 * Pramod is an interface.
 *
 * It contains:
 *
 *      1. Interface variables
 *      2. Abstract method
 */
interface Pramod {

    //==================================================================
    // INTERFACE VARIABLE
    //==================================================================

    /**
     * Interface variable.
     *
     * Java automatically makes this:
     *
     *      public static final int a = 10;
     *
     * public:
     *      Accessible from outside the interface.
     *
     * static:
     *      Belongs to the interface, not to an object.
     *
     * final:
     *      Value cannot be changed after initialization.
     */
    int a = 10;


    //==================================================================
    // INTERFACE VARIABLE
    //==================================================================

    /**
     * Another interface constant.
     *
     * Automatically becomes:
     *
     *      public static final String notes = "JAVA";
     */
    String notes = "JAVA";


    //==================================================================
    // ABSTRACT METHOD
    //==================================================================

    /**
     * Abstract method.
     *
     * Any concrete class implementing Pramod
     * must provide an implementation.
     */
    void display();
}


//======================================================================
// DUTTA CLASS
//======================================================================

/**
 * Dutta implements Pramod.
 *
 * Therefore Dutta must implement:
 *
 *      display()
 */
class Dutta implements Pramod {

    //==================================================================
    // INSTANCE VARIABLE
    //==================================================================

    /**
     * This is a normal instance variable.
     *
     * IMPORTANT:
     *
     * This is NOT an interface variable.
     *
     * Each Dutta object gets its own copy of aa.
     */
    int aa = 10;


    //==================================================================
    // IMPLEMENTATION OF display()
    //==================================================================

    /**
     * Implementation of Pramod.display().
     */
    @Override
    public void display() {

        // 'a' comes from the Pramod interface.
        //
        // Because interface variables are public static final,
        // it can be accessed here.
        System.out.println(a);


        // 'this.aa' refers to the current Dutta object's
        // instance variable.
        System.out.println(this.aa);
    }
}


//======================================================================
// SOMYA CLASS
//======================================================================

/**
 * Somya also implements Pramod.
 *
 * Therefore Somya must implement display().
 */
class Somya implements Pramod {

    //==================================================================
    // IMPLEMENTATION OF display()
    //==================================================================

    /**
     * Implementation of Pramod.display().
     */
    @Override
    public void display() {

        // notes comes from the Pramod interface.
        //
        // It is equivalent to:
        //
        // Pramod.notes
        //
        System.out.println(notes);
    }
}


/*
===============================================================================
EXPECTED OUTPUT
===============================================================================

10
10
JAVA


===============================================================================
UNDERSTANDING THE FIRST 10
===============================================================================

Dutta contains:

    int aa = 10;


Pramod contains:

    int a = 10;


Therefore:

    System.out.println(a);

prints:

    10


And:

    System.out.println(this.aa);

also prints:

    10


They contain the same value, but they are NOT the same variable.


===============================================================================
IMPORTANT DIFFERENCE
===============================================================================

Pramod:

    int a = 10;


is automatically:

    public static final int a = 10;


Dutta:

    int aa = 10;


is:

    instance variable


Conceptually:

    Pramod
       |
       +---- static final a = 10
                   |
                   | one shared constant
                   |
                   ↓
               Interface


    Dutta object 1
       |
       +---- aa


    Dutta object 2
       |
       +---- aa


Every Dutta object can have its own 'aa'.


===============================================================================
STATIC
===============================================================================

Because interface variables are static:

    a

belongs to the interface itself.

Therefore you can explicitly access it using:

    Pramod.a


For example:

    System.out.println(Pramod.a);


Similarly:

    System.out.println(Pramod.notes);


This is often clearer because it tells the reader where the constant
comes from.


===============================================================================
FINAL
===============================================================================

Because interface variables are final:

    a

cannot be changed.

This is NOT allowed:

    a = 20;


This is NOT allowed:

    Pramod.a = 20;


You will get a compilation error.


Why?

Because:

    final

means:

    "This reference/value cannot be reassigned."


===============================================================================
TRY THIS
===============================================================================

If you write:

interface Pramod {

    int a = 10;
}


You can think of it as:

interface Pramod {

    public static final int a = 10;
}


Java automatically adds:

    public
    static
    final


===============================================================================
WHY DOES JAVA MAKE INTERFACE VARIABLES FINAL?
===============================================================================

An interface is primarily a contract.

Its variables are intended to represent constants associated with
that contract.

For example:

interface BrowserConfig {

    int DEFAULT_TIMEOUT = 20;
}


Any class can use:

    BrowserConfig.DEFAULT_TIMEOUT


But no class should modify it.


===============================================================================
REAL-TIME SDET EXAMPLE
===============================================================================

Imagine your automation framework has common timeout values.

You could define:

interface AutomationConstants {

    int IMPLICIT_WAIT = 20;

    int EXPLICIT_WAIT = 30;

    String DEFAULT_BROWSER = "chrome";
}


Because interface variables are automatically constants, these become:

    public static final


Then framework classes can access:

    AutomationConstants.IMPLICIT_WAIT

    AutomationConstants.EXPLICIT_WAIT

    AutomationConstants.DEFAULT_BROWSER


===============================================================================
BUT THERE IS A BETTER MODERN APPROACH
===============================================================================

For simple constants, a dedicated final utility/constants class is
often clearer than using an interface only as a constants container.

Example:

public final class FrameworkConstants {

    public static final int EXPLICIT_WAIT = 30;

    public static final String DEFAULT_BROWSER = "chrome";

    private FrameworkConstants() {
        // Prevent object creation.
    }
}


Then:

    FrameworkConstants.EXPLICIT_WAIT


This makes the intent clearer:

    "This class exists to hold constants."


===============================================================================
SDET EXAMPLE — SELENIUM
===============================================================================

Suppose you have:

public final class FrameworkConstants {

    public static final int EXPLICIT_WAIT = 20;

    public static final int PAGE_LOAD_TIMEOUT = 30;

    public static final String DEFAULT_BROWSER = "chrome";
}


Your BasePage can use:

    wait.until(...)


with:

    FrameworkConstants.EXPLICIT_WAIT


Your DriverFactory can use:

    FrameworkConstants.DEFAULT_BROWSER


This prevents hardcoding the same values throughout the framework.


===============================================================================
INTERFACE VARIABLE + POLYMORPHISM
===============================================================================

You can also access the constant through the interface:

    Pramod.a


Example:

    System.out.println(Pramod.a);

    System.out.println(Pramod.notes);


This is preferable to simply writing:

    a

when you want maximum readability.


===============================================================================
IMPORTANT QUESTION
===============================================================================

Can we create an object of Pramod?

NO.

This is invalid:

    Pramod p = new Pramod();


because Pramod is an interface.


But we can do:

    Pramod p = new Dutta();


This is valid because Dutta implements Pramod.


===============================================================================
INTERFACE METHOD
===============================================================================

Your interface contains:

    void display();


This is automatically:

    public abstract void display();


Therefore Dutta must write:

    @Override
    public void display() {
    }


Same for Somya.


===============================================================================
WHY DOES display() NEED public?
===============================================================================

Interface methods are implicitly public.

So:

    void display();


means:

    public abstract void display();


Therefore implementation must be:

    public void display()


Not:

    private void display()


Not:

    protected void display()


Not:

    void display()


The implementation cannot reduce the visibility.


===============================================================================
INTERFACE CANNOT IMPLEMENT ANOTHER INTERFACE
===============================================================================

At the bottom of your code you commented:

    //interface A implements B{
    //
    //}


This is WRONG.

An interface does NOT use:

    implements


An interface uses:

    extends


Therefore:

    interface A extends B {

    }


is correct.


===============================================================================
WHY?
===============================================================================

Remember:

CLASS:

    class Car implements Engine


INTERFACE:

    interface AdvancedEngine extends Engine


So:

    class
       ↓
    implements
       ↓
    interface


But:

    interface
       ↓
    extends
       ↓
    interface


===============================================================================
MULTIPLE INTERFACE INHERITANCE
===============================================================================

An interface can extend multiple interfaces.

Example:

interface Engine {
    void start();
}


interface Brakes {
    void brake();
}


interface Car extends Engine, Brakes {

}


This is valid.


Diagram:

             Engine
                |
                |
             Car
                |
              Brakes


More accurately:

        Engine       Brakes
           \           /
            \         /
             ↓       ↓
                Car


Car inherits contracts from both interfaces.


===============================================================================
INTERFACE VARIABLE VS INSTANCE VARIABLE
===============================================================================

| Feature | Interface Variable | Instance Variable |
|---|---|---|
| Example | a | aa |
| Automatically static | Yes | No |
| Automatically final | Yes | No |
| Automatically public | Yes | Depends |
| Object-specific | No | Yes |
| Can change value | No | Yes |
| Belongs to | Interface | Object |


Example:

interface Pramod {

    int a = 10;
}


class Dutta {

    int aa = 10;
}


Here:

    a
    ↓
    constant


    aa
    ↓
    object state


===============================================================================
INTERFACE VARIABLE MEMORY CONCEPT
===============================================================================

Conceptually:

Interface:

    Pramod
       |
       +---- static final a
       |
       +---- static final notes


Because they are static, they belong to the class/interface-level
storage concept rather than each object having its own separate copy.


Dutta:

    Object 1
       |
       +---- aa


    Object 2
       |
       +---- aa


Each object has its own instance field.


===============================================================================
COMMON INTERVIEW QUESTION #1
===============================================================================

Q:

Are interface variables public?

YES.

They are implicitly public.


===============================================================================
COMMON INTERVIEW QUESTION #2
===============================================================================

Q:

Are interface variables static?

YES.

They are implicitly static.


===============================================================================
COMMON INTERVIEW QUESTION #3
===============================================================================

Q:

Are interface variables final?

YES.

They are implicitly final.


===============================================================================
COMMON INTERVIEW QUESTION #4
===============================================================================

Q:

Can we change an interface variable?

NO.

Example:

    Pramod.a = 20;

will not compile.


===============================================================================
COMMON INTERVIEW QUESTION #5
===============================================================================

Q:

Can an interface contain instance variables?

NO.

Interface fields are static and final.


===============================================================================
COMMON INTERVIEW QUESTION #6
===============================================================================

Q:

Can an interface have methods?

YES.

Modern Java interfaces can contain:

    abstract methods
    default methods
    static methods
    private methods


You have already learned:

    abstract
    default
    static


Private interface methods are another advanced topic.


===============================================================================
COMMON INTERVIEW QUESTION #7
===============================================================================

Q:

Can an interface implement another interface?

NO.

Correct:

    interface A extends B


Incorrect:

    interface A implements B


===============================================================================
COMMON INTERVIEW QUESTION #8
===============================================================================

Q:

Can an interface extend multiple interfaces?

YES.

Example:

    interface C extends A, B {
    }


===============================================================================
SENIOR SDET CONNECTION
===============================================================================

You will frequently see constants in automation frameworks.

For example:

    FrameworkConstants.EXPLICIT_WAIT

    FrameworkConstants.DEFAULT_BROWSER

    FrameworkConstants.SCREENSHOT_FOLDER

    FrameworkConstants.TEST_DATA_PATH


These prevent:

    hardcoded values everywhere


Instead:

                    Constants
                       ↓
              -------------------
              |        |        |
              ↓        ↓        ↓
           BasePage DriverFactory TestData
              |
              ↓
        Same configuration


This improves:

    Maintainability
          ↓
    Readability
          ↓
    Consistency


===============================================================================
BEST PRACTICE
===============================================================================

Avoid:

    interface Constants {

        int WAIT = 20;
        String BROWSER = "chrome";
    }


when the interface exists ONLY to hold constants.

Prefer:

    public final class FrameworkConstants {

        public static final int WAIT = 20;

        public static final String BROWSER = "chrome";

        private FrameworkConstants() {
        }
    }


Then:

    FrameworkConstants.WAIT


This clearly communicates:

    "This is a constants class."


===============================================================================
YOUR COMPLETE CONCEPT MAP
===============================================================================

INTERFACE

    ↓

Can contain variables

    ↓

Variables are automatically

    public static final

    ↓

Therefore

    CONSTANTS

    ↓

Cannot be reassigned


INTERFACE

    ↓

Can contain abstract methods

    ↓

Implementing class must implement them


INTERFACE

    ↓

Can contain default methods

    ↓

Provides reusable implementation


INTERFACE

    ↓

Can contain static methods

    ↓

Called using interface name


===============================================================================
SENIOR SDET MENTAL MODEL
===============================================================================

When you see:

    interface Something {

        int VALUE = 10;

    }


Immediately think:

    public static final int VALUE = 10;


When you see:

    class MyClass implements Something


Think:

    MyClass
       ↓
    follows Something contract
       +
    gets access to Something's constant
       +
    must implement its abstract methods


===============================================================================
END OF Lab191_Interface_Variables
===============================================================================
*/