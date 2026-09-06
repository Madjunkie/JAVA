package javapractice.ex_17_OOPs;

/**
 * ============================================================================
 * Lab04_ThisKeyword
 * ============================================================================
 * Concept:
 * The 'this' keyword refers to the CURRENT OBJECT of the class.
 *
 * It is mainly used to:
 *
 * 1. Differentiate instance variables from local variables.
 * 2. Access current object's variables.
 * 3. Access current object's methods.
 * 4. Pass current object as an argument.
 * 5. Invoke another constructor using this().
 *
 * Every object has its own copy of instance variables,
 * and 'this' always points to the object that invoked the method.
 * ============================================================================
 */

public class Lab04_ThisKeyword {

    //==========================================================================
    // Instance Variables
    // These variables belong to each object.
    //==========================================================================

    int id;
    String name;
    double salary;


    //==========================================================================
    // Parameterized Constructor
    //
    // Action:
    // Initializes object values using constructor parameters.
    //
    // Concept:
    // Local variables (parameters) have the same names as instance variables.
    // 'this' differentiates the instance variables from constructor parameters.
    //==========================================================================

    public Lab04_ThisKeyword(int id, String name, double salary) {

        System.out.println("Constructor with 'this' keyword");

        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    //==========================================================================
    // displayInfo()
    //
    // Action:
    // Prints current object's information.
    //
    // Concept:
    // 'this.id' refers to the current object's instance variable.
    // Using 'this' is optional here, but improves readability.
    //==========================================================================

    public void displayInfo() {

        System.out.println("--------------------------------");

        System.out.println("ID     : " + this.id);
        System.out.println("Name   : " + this.name);
        System.out.println("Salary : " + this.salary);

        System.out.println("--------------------------------");
    }


    //==========================================================================
    // printThis()
    //
    // Action:
    // Prints the current object's reference.
    //
    // Concept:
    // 'this' stores the reference (memory address) of the current object.
    // By default Java prints:
    //
    // ClassName@HexadecimalHashCode
    //
    // unless toString() is overridden.
    //==========================================================================

    public void printThis() {

        System.out.println("Current Object Reference : " + this);
    }


    //==========================================================================
    // updateSalary()
    //
    // Action:
    // Updates the salary of the current object.
    //
    // Concept:
    // Parameter salary shadows the instance variable salary.
    // 'this.salary' refers to instance variable.
    //==========================================================================

    public void updateSalary(double salary) {

        this.salary = salary;
    }


    //==========================================================================
    // main()
    //
    // Action:
    // Demonstrates how 'this' works with multiple objects.
    //==========================================================================

    public static void main(String[] args) {

        //======================================================================
        // Creating First Object
        //======================================================================

        System.out.println("========== Employee 1 ==========");

        Lab04_ThisKeyword emp1 =
                new Lab04_ThisKeyword(101, "John", 50000);

        emp1.displayInfo();

        emp1.printThis();


        //======================================================================
        // Creating Second Object
        //======================================================================

        System.out.println("\n========== Employee 2 ==========");

        Lab04_ThisKeyword emp2 =
                new Lab04_ThisKeyword(102, "Jane", 60000);

        emp2.displayInfo();

        emp2.printThis();


        //======================================================================
        // Updating Salary
        //======================================================================

        System.out.println("\n========== Updating Salary ==========");

        emp1.updateSalary(55000);

        System.out.println("Salary Updated Successfully");

        emp1.displayInfo();
    }


    //==========================================================================
    // Senior SDET Concepts
    //==========================================================================

    /*
     * ========================================================================
     *                      Senior SDET Concepts
     * ========================================================================
     *
     * 1. What is 'this' Keyword?
     * ------------------------------------------------------------------------
     * 'this' is a reference variable.
     *
     * It always points to the CURRENT OBJECT.
     *
     * Every object has its own 'this' reference.
     *
     * Example:
     *
     * Employee emp1 = new Employee();
     * Employee emp2 = new Employee();
     *
     * emp1.this -> emp1 object
     * emp2.this -> emp2 object
     *
     * ------------------------------------------------------------------------
     * 2. Why do we use 'this'?
     * ------------------------------------------------------------------------
     *
     * Most commonly used when local variables and instance variables
     * have the same name.
     *
     * Example:
     *
     * class Employee{
     *
     *     int id;
     *
     *     Employee(int id){
     *         this.id = id;
     *     }
     * }
     *
     * Without 'this':
     *
     * id = id;
     *
     * Both refer to local variable.
     * Instance variable never gets initialized.
     *
     * ------------------------------------------------------------------------
     * 3. Common Uses of 'this'
     * ------------------------------------------------------------------------
     *
     * ✔ Access current object's variables
     *
     * this.name
     *
     * ------------------------------------------------
     *
     * ✔ Access current object's methods
     *
     * this.displayInfo();
     *
     * ------------------------------------------------
     *
     * ✔ Constructor Chaining
     *
     * this();
     *
     * Calls another constructor within the same class.
     *
     * ------------------------------------------------
     *
     * ✔ Pass current object
     *
     * someMethod(this);
     *
     * Frequently used in Framework Development.
     *
     * ------------------------------------------------
     *
     * ✔ Return current object
     *
     * return this;
     *
     * Used in Builder Design Pattern.
     *
     * ------------------------------------------------------------------------
     * 4. Real-Time Automation Usage
     * ------------------------------------------------------------------------
     *
     * The 'this' keyword is extensively used in Selenium Automation
     * Frameworks to initialize objects, avoid variable shadowing,
     * support method chaining, and implement reusable Page Objects.
     *
     * ------------------------------------------------
     * Example 1: Page Object Initialization
     * ------------------------------------------------
     *
     * public class LoginPage {
     *
     *     private WebDriver driver;
     *
     *     public LoginPage(WebDriver driver){
     *         this.driver = driver;
     *     }
     * }
     *
     * Here:
     *
     * Left Side  -> Instance Variable
     * Right Side -> Constructor Parameter
     *
     * ------------------------------------------------
     * Example 2: DriverFactory
     * ------------------------------------------------
     *
     * public class DriverFactory{
     *
     *     private WebDriver driver;
     *
     *     public DriverFactory(WebDriver driver){
     *         this.driver = driver;
     *     }
     * }
     *
     * ------------------------------------------------
     * Example 3: ConfigReader
     * ------------------------------------------------
     *
     * public class ConfigReader{
     *
     *     private Properties prop;
     *
     *     public ConfigReader(Properties prop){
     *         this.prop = prop;
     *     }
     * }
     *
     * ------------------------------------------------
     * Example 4: Method Chaining in Page Objects
     * ------------------------------------------------
     *
     * public LoginPage enterUsername(String username){
     *     usernameTxt.sendKeys(username);
     *     return this;
     * }
     *
     * public LoginPage enterPassword(String password){
     *     passwordTxt.sendKeys(password);
     *     return this;
     * }
     *
     * public HomePage clickLogin(){
     *     loginBtn.click();
     *     return new HomePage(driver);
     * }
     *
     * Test Execution:
     *
     * LoginPage loginPage = new LoginPage(driver);
     *
     * loginPage
     *      .enterUsername("admin")
     *      .enterPassword("admin123")
     *      .clickLogin();
     *
     * ------------------------------------------------
     * Example 5: Builder Pattern
     * ------------------------------------------------
     *
     * public Employee setName(String name){
     *     this.name = name;
     *     return this;
     * }
     *
     * public Employee setSalary(double salary){
     *     this.salary = salary;
     *     return this;
     * }
     *
     * Employee emp =
     *      new Employee()
     *          .setName("John")
     *          .setSalary(50000);
     *
     * ------------------------------------------------
     * Example 6: Updating Current Object
     * ------------------------------------------------
     *
     * public LoginPage clearUsername(){
     *     username.clear();
     *     return this;
     * }
     *
     * Returning 'this' allows multiple actions
     * on the same page object without creating
     * additional objects.
     *
     * ------------------------------------------------
     * Benefits in Automation Frameworks
     * ------------------------------------------------
     *
     * ✔ Eliminates variable shadowing.
     *
     * ✔ Improves code readability.
     *
     * ✔ Supports Fluent Page Object Model.
     *
     * ✔ Enables Method Chaining.
     *
     * ✔ Makes Page Objects reusable.
     *
     * ✔ Simplifies Dependency Injection.
     *
     * ✔ Reduces duplicate object creation.
     *
     * ------------------------------------------------------------------------
     * 5. Builder Pattern Example
     * ------------------------------------------------------------------------
     *
     * public Employee setName(String name){
     *     this.name = name;
     *     return this;
     * }
     *
     * Employee emp = new Employee()
     *                  .setName("John")
     *                  .setSalary(50000);
     *
     * This is called Method Chaining.
     *
     * ------------------------------------------------------------------------
     * 6. Interview Questions
     * ------------------------------------------------------------------------
     *
     * Q1. What does 'this' keyword represent?
     *
     * Answer:
     * Current object reference.
     *
     * ------------------------------------------------
     *
     * Q2. Can 'this' be used inside static methods?
     *
     * Answer:
     * No.
     *
     * Static methods belong to the class,
     * not to any object.
     *
     * Therefore 'this' is unavailable.
     *
     * ------------------------------------------------
     *
     * Q3. Can 'this' call another constructor?
     *
     * Answer:
     * Yes.
     *
     * Using:
     *
     * this();
     *
     * It must be the FIRST statement inside the constructor.
     *
     * ------------------------------------------------
     *
     * Q4. What happens if we don't use 'this'
     * when parameter names are same?
     *
     * Answer:
     *
     * Local variable shadows the instance variable.
     *
     * The instance variable remains unchanged.
     *
     * ------------------------------------------------------------------------
     * 7. Best Practices
     * ------------------------------------------------------------------------
     *
     * ✔ Use 'this' whenever constructor parameters have the same
     * names as instance variables.
     *
     * ✔ Use meaningful variable names.
     *
     * ✔ Prefer constructor initialization instead of setter methods
     * for mandatory fields.
     *
     * ✔ Use constructor chaining with this() to reduce duplicate code.
     *
     * ✔ Use 'this' in Builder Pattern implementations.
     *
     * ------------------------------------------------------------------------
     * 8. Time Complexity
     * ------------------------------------------------------------------------
     *
     * Accessing instance variables using 'this'
     *
     * Time Complexity:
     *
     * O(1)
     *
     * Since it directly accesses the object's memory reference.
     *
     * ========================================================================
     */
}