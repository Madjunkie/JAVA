package javapractice.ex_17_OOPs;

/**
 * Lab11_InterviewQuestions - Constructor Interview Questions and Answers
 *
 * This class contains common interview questions about constructors
 */
public class Lab11_InterviewQuestions {

    /*
     * Q1: What is a Constructor?
     * A: A constructor is a special method used to initialize objects. It has the same name as the class
     *    and no return type. It is called automatically when an object is created using 'new' keyword.
     *
     * Q2: What is the difference between Constructor and Method?
     * A: 
     * - Constructor: Same name as class, No return type, Called automatically, Used for initialization
     * - Method: Different name, Has return type, Called explicitly, Used for functionality
     *
     * Q3: What is Default Constructor?
     * A: A constructor with no parameters provided by Java implicitly if no constructor is defined.
     *    Initializes object with default values (0, null, false, etc.)
     *
     * Q4: Can we make a constructor final?
     * A: No, constructors cannot be final, static, or abstract.
     *
     * Q5: Can a constructor be inherited?
     * A: No, constructors are not inherited. However, child class must call parent constructor using super().
     *
     * Q6: What is Constructor Overloading?
     * A: Having multiple constructors with different parameter lists in the same class.
     *
     * Q7: What is 'this' keyword?
     * A: 'this' refers to the current object. It distinguishes between instance and local variables.
     *
     * Q8: What is 'super()' keyword?
     * A: 'super()' calls the parent class constructor. Must be the first statement in child constructor.
     *
     * Q9: What is Constructor Chaining?
     * A: Calling one constructor from another using this() keyword to reuse constructor code.
     *
     * Q10: Can we use return statement in constructor?
     * A: No explicit return, but return statement without value can be used to exit constructor early.
     *
     * Q11: What is Singleton Pattern?
     * A: A design pattern that restricts class instantiation to a single object using private constructor
     *    and static method to get instance.
     *
     * Q12: Can constructor be private?
     * A: Yes, private constructors restrict object creation from outside class (used in Singleton pattern).
     *
     * Q13: What is Constructor Injection?
     * A: Passing dependencies to class through constructor. Used in frameworks like Spring.
     *
     * Q14: Can we overload main() method?
     * A: Yes, we can overload main() but JVM calls main(String[] args) specifically.
     *
     * Q15: What happens if child class doesn't call super()?
     * A: Java automatically calls super() if not explicitly called.
     */

    // Example class demonstrating some concepts
    static class Question {
        String question;
        String answer;

        public Question(String question, String answer) {
            this.question = question;
            this.answer = answer;
        }

        public void display() {
            System.out.println("\n" + question);
            System.out.println("Answer: " + answer);
        }
    }

    public static void main(String[] args) {
        Question q1 = new Question(
            "Q1: What is a Constructor?",
            "A constructor is a special method used to initialize objects with the same name as class and no return type."
        );
        q1.display();

        Question q2 = new Question(
            "Q2: What is Constructor Overloading?",
            "Having multiple constructors with different parameter lists in the same class."
        );
        q2.display();

        Question q3 = new Question(
            "Q3: What is Singleton Pattern?",
            "A design pattern that restricts class instantiation to a single object."
        );
        q3.display();

        Question q4 = new Question(
            "Q4: What is Constructor Injection?",
            "Passing dependencies to a class through constructor (used in Spring framework)."
        );
        q4.display();

        Question q5 = new Question(
            "Q5: Can constructors be inherited?",
            "No, constructors are not inherited. Child class must call parent constructor using super()."
        );
        q5.display();
    }
}
