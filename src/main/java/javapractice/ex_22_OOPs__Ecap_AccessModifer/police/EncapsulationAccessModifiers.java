package javapractice.ex_22_OOPs__Ecap_AccessModifer.police; /**
 * ============================================================================
 * OOPs - Encapsulation & Access Modifiers
 * ============================================================================
 *
 * Concept:
 * This class demonstrates:
 *
 * 1. Object-Oriented Programming (OOP)
 * 2. Encapsulation
 * 3. Data Hiding
 * 4. Access Modifiers
 *      - private
 *      - default
 *      - protected
 *      - public
 * 5. Getters and Setters
 * 6. Controlled Access
 * 7. this keyword
 * 8. Encapsulation in Selenium Page Objects
 * 9. Encapsulation in Automation Framework Design
 *
 * Why Java provides Encapsulation:
 *
 * Encapsulation allows us to:
 * - Protect object data
 * - Control how data is accessed
 * - Validate data before changing it
 * - Reduce coupling
 * - Improve maintainability
 * - Improve framework design
 *
 * Senior SDET importance:
 *
 * Encapsulation is heavily used in:
 * - Selenium Page Objects
 * - Playwright Page Objects
 * - REST Assured API clients
 * - BasePage
 * - DriverFactory
 * - ConfigReader
 * - Test data classes
 * - Utility classes
 * - Framework components
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * WHAT IS ENCAPSULATION?
 * ============================================================================
 *
 * Simple definition:
 *
 * Encapsulation means:
 *
 * "Hiding internal data and providing controlled access to that data."
 *
 *
 * Real-life example:
 *
 * ATM
 *  |
 *  +--> Enter PIN
 *  |
 *  +--> Check Balance
 *  |
 *  +--> Withdraw Money
 *  |
 *  +--> Deposit Money
 *          |
 *          v
 *     Bank's internal data
 *
 *
 * The customer does NOT directly access the bank database.
 *
 * The ATM provides controlled operations.
 *
 *
 * Java follows a similar approach:
 *
 * Object
 *  |
 *  +--> private data        <-- Hidden
 *  |
 *  +--> public methods      <-- Controlled access
 *
 *
 * This is Encapsulation.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * WHY DO WE NEED ENCAPSULATION?
 * ============================================================================
 *
 * Without encapsulation:
 *
 * public double salary;
 *
 * Another class could do:
 *
 * employee.salary = -50000;
 *
 * There is no control over the value.
 *
 *
 * With encapsulation:
 *
 * private double salary;
 *
 * public void setSalary(double salary) {
 *
 *     if (salary >= 0) {
 *         this.salary = salary;
 *     }
 * }
 *
 *
 * Execution:
 *
 * setSalary(-50000)
 *       |
 *       v
 * Validation
 *       |
 *       v
 * Invalid value
 *       |
 *       v
 * Value is NOT changed
 *
 *
 * Main benefits:
 *
 * - Data protection
 * - Controlled access
 * - Validation
 * - Maintainability
 * - Reduced coupling
 * - Better framework design
 * - Easier debugging
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * ACCESS MODIFIERS
 * ============================================================================
 *
 * Java provides four main access levels:
 *
 * 1. private
 * 2. default
 * 3. protected
 * 4. public
 *
 *
 * Easy way to remember:
 *
 * private
 *    |
 *    v
 * Very restricted
 *
 * default
 *    |
 *    v
 * Same package
 *
 * protected
 *    |
 *    v
 * Same package + inheritance
 *
 * public
 *    |
 *    v
 * Accessible wherever the class/member is accessible
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * ACCESS MODIFIER COMPARISON
 * ============================================================================
 *
 * ---------------------------------------------------------------------------
 * Modifier       Same Class    Same Package    Subclass    Other Package
 * ---------------------------------------------------------------------------
 * private           YES            NO             NO            NO
 *
 * default           YES            YES            YES*          NO
 *
 * protected         YES            YES            YES           YES*
 *
 * public            YES            YES            YES           YES
 * ---------------------------------------------------------------------------
 *
 * * Subject to Java's package/inheritance access rules.
 *
 * ============================================================================
 */


/**
 * ============================================================================
 * Employee
 * ============================================================================
 *
 * This class demonstrates Encapsulation.
 *
 * The employee's internal data is private.
 *
 * Outside classes cannot directly modify the data.
 *
 * They must use public methods.
 * ============================================================================
 */
public class EncapsulationAccessModifiers {

    //======================================================================
    // Instance Variables
    //======================================================================

    /*
     * private:
     *
     * This variable can only be directly accessed inside this class.
     *
     * This is DATA HIDING.
     */
    private String name;

    /*
     * salary is private.
     *
     * Outside classes cannot directly execute:
     *
     * employee.salary = 50000;
     *
     * They must use setSalary().
     */
    private double salary;


    /*
     * protected:
     *
     * Protected members can be accessed:
     *
     * 1. Inside the same class
     * 2. Inside the same package
     * 3. Through inheritance under Java's protected-access rules
     *
     * This is commonly seen in BasePage classes.
     */
    protected String employeeDepartment;


    /*
     * default / package-private:
     *
     * No access modifier is written.
     *
     * This means:
     *
     * String employeeType;
     *
     * The member can be accessed by classes in the same package.
     */
    String employeeType;


    /*
     * public:
     *
     * Public members can be accessed wherever the class/member
     * is accessible.
     */
    public String companyName;


    //======================================================================
    // Constructor
    //======================================================================

    /**
     * ======================================================================
     * Constructor
     * ======================================================================
     *
     * Purpose:
     * Initializes an Employee object.
     *
     * Action:
     * Receives employee information and stores it inside the object.
     *
     * Concept:
     * Demonstrates constructor initialization and the this keyword.
     * ======================================================================
     */
    public EncapsulationAccessModifiers(
            String name,
            double salary,
            String employeeDepartment,
            String employeeType,
            String companyName) {

        /*
         * this.name
         *
         * |
         * v
         * Current object's instance variable.
         *
         *
         * name
         *
         * |
         * v
         * Constructor parameter.
         *
         *
         * Therefore:
         *
         * this.name = name;
         *
         * means:
         *
         * Current object's name = constructor parameter name
         */
        this.name = name;

        /*
         * Same concept:
         *
         * this.salary
         *       |
         *       v
         * Instance variable
         *
         * salary
         *       |
         *       v
         * Constructor parameter
         */
        this.salary = salary;

        this.employeeDepartment = employeeDepartment;

        this.employeeType = employeeType;

        this.companyName = companyName;
    }


    //======================================================================
    // Getter - getName()
    //======================================================================

    /**
     * ======================================================================
     * getName()
     * ======================================================================
     *
     * Purpose:
     * Returns the employee name.
     *
     * Action:
     * Reads the private name variable.
     *
     * Concept:
     * Demonstrates controlled READ access using a getter.
     *
     * GET = READ
     * ======================================================================
     */
    public String getName() {

        return name;
    }


    //======================================================================
    // Setter - setName()
    //======================================================================

    /**
     * ======================================================================
     * setName()
     * ======================================================================
     *
     * Purpose:
     * Changes the employee name.
     *
     * Action:
     * Receives a new name and stores it in the object.
     *
     * Concept:
     * Demonstrates controlled WRITE access using a setter.
     *
     * SET = MODIFY
     * ======================================================================
     */
    public void setName(String name) {

        this.name = name;
    }


    //======================================================================
    // Getter - getSalary()
    //======================================================================

    /**
     * ======================================================================
     * getSalary()
     * ======================================================================
     *
     * Purpose:
     * Returns the employee salary.
     *
     * Action:
     * Reads the private salary variable.
     *
     * Concept:
     * Demonstrates controlled access to private data.
     * ======================================================================
     */
    public double getSalary() {

        return salary;
    }


    //======================================================================
    // Setter - setSalary()
    //======================================================================

    /**
     * ======================================================================
     * setSalary()
     * ======================================================================
     *
     * Purpose:
     * Changes the employee salary.
     *
     * Action:
     * Validates the salary before assigning it.
     *
     * Concept:
     * Demonstrates encapsulation with validation.
     *
     * This is better than simply exposing the salary as public.
     * ======================================================================
     */
    public void setSalary(double salary) {

        /*
         * Business validation.
         *
         * Salary cannot be negative.
         */
        if (salary >= 0) {

            /*
             * this.salary
             *
             * |
             * v
             * Current object's salary
             *
             *
             * salary
             *
             * |
             * v
             * Method parameter
             *
             *
             * Assignment:
             *
             * Current object's salary = supplied salary
             */
            this.salary = salary;

            System.out.println("Salary updated successfully.");

        } else {

            /*
             * Invalid data is rejected.
             *
             * This is one of the important benefits of encapsulation.
             */
            System.out.println("Invalid salary. Salary cannot be negative.");
        }
    }


    //======================================================================
    // displayInfo()
    //======================================================================

    /**
     * ======================================================================
     * displayInfo()
     * ======================================================================
     *
     * Purpose:
     * Displays employee information.
     *
     * Action:
     * Reads the object's variables and prints them.
     *
     * Concept:
     * Demonstrates an instance method accessing object state.
     * ======================================================================
     */
    public void displayInfo() {

        System.out.println("Employee Name       : " + name);

        System.out.println("Employee Salary     : " + salary);

        System.out.println("Department          : " + employeeDepartment);

        System.out.println("Employee Type       : " + employeeType);

        System.out.println("Company             : " + companyName);
    }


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
     * Creates an Employee object and demonstrates encapsulation.
     *
     * Concept:
     * Demonstrates object creation, constructor execution,
     * getters, setters and controlled access.
     * ======================================================================
     */
    public static void main(String[] args) {


        //==================================================================
        // STEP 1 - Create Employee Object
        //==================================================================

        /*
         * Object creation:
         *
         * new EncapsulationAccessModifiers(...)
         *
         * |
         * v
         * Creates an object in Heap memory.
         *
         *
         * Constructor executes automatically.
         *
         *
         * Execution:
         *
         * new
         *  |
         *  v
         * Memory allocated
         *  |
         *  v
         * Constructor called
         *  |
         *  v
         * Variables initialized
         *  |
         *  v
         * Object ready
         *
         */
        EncapsulationAccessModifiers employee =
                new EncapsulationAccessModifiers(
                        "Madhu",
                        75000,
                        "Automation",
                        "SDET",
                        "ABC Technologies"
                );


        //==================================================================
        // STEP 2 - Display Employee Information
        //==================================================================

        /*
         * Calling public method:
         *
         * employee.displayInfo();
         *
         * |
         * v
         * displayInfo()
         * |
         * v
         * Reads object variables
         * |
         * v
         * Prints employee information
         */
        employee.displayInfo();


        //==================================================================
        // STEP 3 - Read Private Variable Using Getter
        //==================================================================

        /*
         * We CANNOT do:
         *
         * System.out.println(employee.name);
         *
         * because name is private.
         *
         *
         * Instead:
         *
         * employee.getName()
         *
         * |
         * v
         * Public getter
         * |
         * v
         * Access private name
         * |
         * v
         * Return name
         */
        System.out.println(
                "Employee Name using Getter: "
                        + employee.getName()
        );


        //==================================================================
        // STEP 4 - Modify Private Variable Using Setter
        //==================================================================

        /*
         * We CANNOT directly do:
         *
         * employee.salary = 90000;
         *
         * because salary is private.
         *
         *
         * Instead:
         *
         * employee.setSalary(90000);
         *
         * |
         * v
         * Setter called
         * |
         * v
         * Validation performed
         * |
         * v
         * Valid value
         * |
         * v
         * salary updated
         */
        employee.setSalary(90000);


        //==================================================================
        // STEP 5 - Verify Updated Salary
        //==================================================================

        System.out.println(
                "Updated Salary: "
                        + employee.getSalary()
        );


        //==================================================================
        // STEP 6 - Test Validation
        //==================================================================

        /*
         * Try to set an invalid salary.
         *
         * The setter protects the object from invalid data.
         */
        employee.setSalary(-50000);


        //==================================================================
        // STEP 7 - Display Final Information
        //==================================================================

        employee.displayInfo();
    }
}


/*
 * ============================================================================
 * SENIOR SDET CONCEPTS
 * ============================================================================
 */


/*
 * ============================================================================
 * 1. WHAT IS ENCAPSULATION?
 * ============================================================================
 *
 * Encapsulation is an OOP principle where:
 *
 * - Data is kept inside an object.
 * - Internal state is protected.
 * - Access is controlled through methods.
 *
 *
 * Typical Java implementation:
 *
 * private field
 *      |
 *      v
 * public method
 *      |
 *      v
 * controlled access
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 2. WHY DO WE USE ENCAPSULATION?
 * ============================================================================
 *
 * Without encapsulation:
 *
 * Test / Application
 *        |
 *        v
 * Direct access to data
 *        |
 *        v
 * Invalid state possible
 *
 *
 * With encapsulation:
 *
 * Test / Application
 *        |
 *        v
 * Public method
 *        |
 *        v
 * Validation / Business Logic
 *        |
 *        v
 * Object state
 *
 *
 * Advantages:
 *
 * - Data protection
 * - Validation
 * - Maintainability
 * - Reduced coupling
 * - Better abstraction
 * - Cleaner APIs
 * - Better framework design
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 3. INTERNAL WORKING
 * ============================================================================
 *
 * When we execute:
 *
 * Employee employee = new Employee();
 *
 *
 * Conceptually:
 *
 * Stack
 * +----------------------+
 * | employee             |
 * |       |              |
 * +-------|--------------+
 *         |
 *         | reference
 *         v
 *
 * Heap
 * +----------------------+
 * | Employee Object      |
 * |                      |
 * | name                 |
 * | salary               |
 * +----------------------+
 *
 *
 * When:
 *
 * employee.setSalary(90000);
 *
 * execution becomes:
 *
 * employee
 *    |
 *    v
 * setSalary()
 *    |
 *    v
 * validation
 *    |
 *    v
 * this.salary = salary
 *    |
 *    v
 * object state updated
 *
 *
 * Important:
 *
 * private is a Java language access-control mechanism.
 *
 * It does NOT mean that the data is physically hidden from the JVM.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 4. ACCESS MODIFIERS
 * ============================================================================
 *
 * ---------------------------------------------------------------------------
 * private
 * ---------------------------------------------------------------------------
 *
 * Most restrictive.
 *
 * Accessible directly only inside the declaring class.
 *
 *
 * Example:
 *
 * private WebDriver driver;
 *
 *
 * ---------------------------------------------------------------------------
 * default
 * ---------------------------------------------------------------------------
 *
 * If no modifier is specified:
 *
 * String username;
 *
 * This is package-private.
 *
 * Accessible to classes in the same package.
 *
 *
 * ---------------------------------------------------------------------------
 * protected
 * ---------------------------------------------------------------------------
 *
 * Accessible:
 *
 * - Within the same class
 * - Within the same package
 * - Through inheritance under Java's protected-access rules
 *
 *
 * Common automation example:
 *
 * protected WebDriver driver;
 *
 *
 * ---------------------------------------------------------------------------
 * public
 * ---------------------------------------------------------------------------
 *
 * Accessible from anywhere the class/member itself is accessible.
 *
 *
 * Example:
 *
 * public void login() {
 *
 * }
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 5. SYNTAX BREAKDOWN
 * ============================================================================
 *
 * Example:
 *
 * private String name;
 *
 *
 * private
 *    |
 *    v
 * Access modifier
 *
 *
 * String
 *    |
 *    v
 * Data type
 *
 *
 * name
 *    |
 *    v
 * Variable name
 *
 *
 * ;
 *    |
 *    v
 * Statement terminator
 *
 *
 *
 * Example:
 *
 * public void setSalary(double salary)
 *
 *
 * public
 *    |
 *    v
 * Accessible from outside the class
 *
 *
 * void
 *    |
 *    v
 * Method does not return a value
 *
 *
 * setSalary
 *    |
 *    v
 * Method name
 *
 *
 * double salary
 *    |
 *    v
 * Parameter
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 6. GETTERS AND SETTERS
 * ============================================================================
 *
 * Getter:
 *
 * Used to READ data.
 *
 *
 * public String getName() {
 *
 *     return name;
 * }
 *
 *
 * Setter:
 *
 * Used to MODIFY data.
 *
 *
 * public void setName(String name) {
 *
 *     this.name = name;
 * }
 *
 *
 * Easy memory trick:
 *
 * GET
 *  |
 *  v
 * READ
 *
 *
 * SET
 *  |
 *  v
 * MODIFY
 *
 *
 * IMPORTANT:
 *
 * Do NOT automatically create getters and setters for every field.
 *
 * Good encapsulation means controlled access.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 7. THIS KEYWORD
 * ============================================================================
 *
 * Example:
 *
 * this.salary = salary;
 *
 *
 * this
 *    |
 *    v
 * Current object reference
 *
 *
 * this.salary
 *    |
 *    v
 * Instance variable belonging to current object
 *
 *
 * salary
 *    |
 *    v
 * Method / constructor parameter
 *
 *
 * =
 *    |
 *    v
 * Assignment
 *
 *
 * Complete meaning:
 *
 * Current object's salary =
 * supplied salary parameter
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 8. REAL-TIME AUTOMATION USAGE
 * ============================================================================
 *
 * Encapsulation is extremely important in automation frameworks.
 *
 *
 * Example Selenium Page Object:
 *
 *
 * public class LoginPage {
 *
 *     private WebDriver driver;
 *
 *     private By username =
 *             By.id("username");
 *
 *     private By password =
 *             By.id("password");
 *
 *     private By loginButton =
 *             By.id("login");
 *
 *
 *     public LoginPage(WebDriver driver) {
 *
 *         this.driver = driver;
 *     }
 *
 *
 *     public LoginPage enterUsername(String username) {
 *
 *         driver.findElement(this.username)
 *               .sendKeys(username);
 *
 *         return this;
 *     }
 *
 *
 *     public LoginPage enterPassword(String password) {
 *
 *         driver.findElement(this.password)
 *               .sendKeys(password);
 *
 *         return this;
 *     }
 *
 *
 *     public HomePage clickLogin() {
 *
 *         driver.findElement(loginButton)
 *               .click();
 *
 *         return new HomePage(driver);
 *     }
 * }
 *
 *
 * ============================================================================
 * EXPLANATION
 * ============================================================================
 *
 * private WebDriver driver;
 *
 *       |
 *       v
 *
 * Browser instance is internal to LoginPage.
 *
 *
 * private By username;
 *
 *       |
 *       v
 *
 * Locator implementation is hidden.
 *
 *
 * public enterUsername();
 *
 *       |
 *       v
 *
 * Test gets a business-level operation.
 *
 *
 * public clickLogin();
 *
 *       |
 *       v
 *
 * Test does not need to know how Selenium performs the click.
 *
 *
 * ============================================================================
 *
 * Test class:
 *
 * loginPage.enterUsername("admin");
 * loginPage.enterPassword("password");
 * loginPage.clickLogin();
 *
 *
 * Instead of:
 *
 * driver.findElement(By.id("username")).sendKeys("admin");
 * driver.findElement(By.id("password")).sendKeys("password");
 * driver.findElement(By.id("login")).click();
 *
 *
 * The Page Object hides Selenium implementation details.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 9. WHY THIS HELPS A SENIOR SDET
 * ============================================================================
 *
 *
 * Imagine 100 test cases use the login page.
 *
 *
 * WITHOUT ENCAPSULATION
 *
 * 100 Test Classes
 *        |
 *        v
 * Direct Selenium locators
 *        |
 *        v
 * By.id("username")
 *
 *
 * If locator changes:
 *
 * By.id("username")
 *
 *       becomes
 *
 * By.name("email")
 *
 *
 * You may need to update many tests.
 *
 *
 * ---------------------------------------------------------------------------
 *
 *
 * WITH ENCAPSULATION
 *
 * 100 Test Classes
 *        |
 *        v
 * LoginPage
 *        |
 *        v
 * private locator
 *
 *
 * Only LoginPage needs modification.
 *
 *
 * This gives:
 *
 * - Maintainability
 * - Reusability
 * - Low coupling
 * - Better scalability
 * - Easier refactoring
 * - Cleaner test cases
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 10. BASEPAGE EXAMPLE
 * ============================================================================
 *
 * A real Selenium framework might use:
 *
 *
 * public class BasePage {
 *
 *     protected WebDriver driver;
 *
 *
 *     protected void click(By locator) {
 *
 *         driver.findElement(locator).click();
 *     }
 *
 *
 *     protected void type(By locator, String text) {
 *
 *         driver.findElement(locator).sendKeys(text);
 *     }
 * }
 *
 *
 *
 * Then:
 *
 *
 * public class LoginPage extends BasePage {
 *
 *     private By username =
 *             By.id("username");
 *
 *
 *     public void enterUsername(String username) {
 *
 *         type(this.username, username);
 *     }
 * }
 *
 *
 * Execution:
 *
 * Test
 *   |
 *   v
 * LoginPage.enterUsername()
 *   |
 *   v
 * BasePage.type()
 *   |
 *   v
 * WebDriver
 *   |
 *   v
 * Browser
 *
 *
 * This is encapsulation combined with inheritance.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 11. ENCAPSULATION VS ABSTRACTION
 * ============================================================================
 *
 * These concepts are related but different.
 *
 *
 * ENCAPSULATION
 *
 * "Do not directly touch my internal data."
 *
 *
 * Focus:
 *
 * - Data protection
 * - Controlled access
 * - Access modifiers
 *
 *
 * Example:
 *
 * private WebDriver driver;
 *
 *
 *
 * ABSTRACTION
 *
 * "You don't need to know how I perform the operation."
 *
 *
 * Focus:
 *
 * - Hide implementation complexity
 * - Expose only necessary behavior
 *
 *
 * Example:
 *
 * loginPage.login(username, password);
 *
 *
 * The test doesn't care how login() internally works.
 *
 *
 * Simple memory trick:
 *
 * Encapsulation
 *      |
 *      v
 * Protect internal state
 *
 *
 * Abstraction
 *      |
 *      v
 * Hide unnecessary complexity
 *
 *
 * Real automation frameworks use BOTH.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 12. ENCAPSULATION BEST PRACTICES
 * ============================================================================
 *
 * 1. Keep fields private by default.
 *
 * Example:
 *
 * private WebDriver driver;
 *
 *
 * 2. Do not make everything public.
 *
 * Avoid:
 *
 * public WebDriver driver;
 *
 *
 * 3. Expose behavior instead of internal implementation.
 *
 * Prefer:
 *
 * loginPage.login(username, password);
 *
 *
 * Instead of:
 *
 * loginPage.usernameField.sendKeys(username);
 * loginPage.passwordField.sendKeys(password);
 * loginPage.loginButton.click();
 *
 *
 * 4. Keep Page Object locators private.
 *
 * private By loginButton;
 *
 *
 * 5. Validate data where appropriate.
 *
 * Example:
 *
 * if (timeout <= 0) {
 *
 *     throw new IllegalArgumentException(
 *             "Timeout must be greater than zero");
 * }
 *
 *
 * 6. Avoid unnecessary getters and setters.
 *
 * Not every internal field needs to be exposed.
 *
 *
 * 7. Follow SOLID principles.
 *
 * 8. Keep implementation details inside the appropriate layer.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 13. COMMON BEGINNER MISTAKES
 * ============================================================================
 *
 * Mistake 1:
 *
 * Making everything public.
 *
 * Example:
 *
 * public WebDriver driver;
 *
 * Poor encapsulation.
 *
 *
 * Mistake 2:
 *
 * Thinking getters/setters automatically mean good design.
 *
 * They do not.
 *
 * You should expose only what is necessary.
 *
 *
 * Mistake 3:
 *
 * Confusing private and protected.
 *
 *
 * private
 *    |
 *    v
 * Mainly current class
 *
 *
 * protected
 *    |
 *    v
 * Package + inheritance scenarios
 *
 *
 * Mistake 4:
 *
 * Exposing Page Object locators.
 *
 * Avoid allowing test classes to directly manipulate internal locators.
 *
 *
 * Mistake 5:
 *
 * Exposing WebDriver unnecessarily.
 *
 * Tests should normally interact with page/service methods rather than
 * directly manipulating framework internals.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 14. INTERVIEW QUESTIONS
 * ============================================================================
 *
 *
 * Q1. What is encapsulation?
 *
 * Answer:
 *
 * Encapsulation is an OOP principle where data and behavior are bundled
 * together while direct access to internal state is restricted and
 * controlled through methods.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q2. How do you achieve encapsulation in Java?
 *
 * Answer:
 *
 * Primarily by making fields private and exposing controlled methods such
 * as getters, setters, or business-level methods when required.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q3. What are the four access modifiers in Java?
 *
 * Answer:
 *
 * private
 * default
 * protected
 * public
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q4. Which access modifier is the most restrictive?
 *
 * Answer:
 *
 * private.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q5. What is the difference between private and protected?
 *
 * Answer:
 *
 * private members are directly accessible only within the declaring class.
 * protected members are accessible within the same package and through
 * inheritance subject to Java's access rules.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q6. Is encapsulation the same as data hiding?
 *
 * Answer:
 *
 * They are closely related but not identical.
 *
 * Data hiding focuses on restricting access to internal state.
 *
 * Encapsulation is the broader practice of bundling state and behavior
 * together and controlling access to the internal state.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q7. Why are Page Object locators usually private?
 *
 * Answer:
 *
 * To hide implementation details and prevent test classes from becoming
 * tightly coupled to UI locators.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q8. Why should WebDriver usually not be public?
 *
 * Answer:
 *
 * To prevent unrestricted access to the browser implementation and
 * encourage framework/page-level abstraction.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q9. Does Java encapsulation provide complete security?
 *
 * Answer:
 *
 * No.
 *
 * Access modifiers provide Java-level access control. They are not a
 * complete application security mechanism.
 *
 *
 * ---------------------------------------------------------------------------
 *
 * Q10. How does encapsulation help an automation framework?
 *
 * Answer:
 *
 * It hides implementation details, reduces coupling, centralizes changes,
 * improves maintainability, and allows tests to interact with
 * business-level methods instead of low-level Selenium or API operations.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 15. TIME COMPLEXITY
 * ============================================================================
 *
 * Time Complexity is not directly applicable to encapsulation itself because
 * encapsulation is an object-oriented design principle rather than an
 * algorithmic operation.
 *
 *
 * Individual methods inside an encapsulated class can have their own
 * time complexity.
 *
 * ============================================================================
 */


/*
 * ============================================================================
 * 16. SENIOR SDET MENTAL MODEL
 * ============================================================================
 *
 *
 *                         OOP
 *                          |
 *                 +--------+--------+
 *                 |                 |
 *                 v                 v
 *          Encapsulation       Abstraction
 *                 |                 |
 *                 v                 v
 *            Protect data      Hide complexity
 *                 |                 |
 *                 +--------+--------+
 *                          |
 *                          v
 *                   Clean Framework
 *                          |
 *                          v
 *                Page Objects / Services
 *                          |
 *                          v
 *                     Test Classes
 *                          |
 *                          v
 *                 Maintainable Tests
 *
 *
 * ============================================================================
 *
 * Most important automation principle:
 *
 *
 * Test
 *   |
 *   v
 * Business-level method
 *   |
 *   v
 * Page / Service / Utility
 *   |
 *   v
 * Internal implementation
 *   |
 *   v
 * Selenium / API / Framework
 *
 *
 * The test should describe WHAT it wants to do,
 * rather than HOW every low-level operation is performed.
 *
 *
 * This is where Encapsulation becomes a Senior SDET skill.
 *
 * ============================================================================
 */