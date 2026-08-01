package javapractice.ex_10_For_Loop;

public class Lab103_For_If_LOOP {

    public static void main(String[] args) {

        //======================================================================
        System.out.println("===== IF ELSE EXAMPLE =====");
        //======================================================================
        for (int tejas = 0; tejas < 18; tejas++) {
            if (tejas > 15) {
                System.out.println("Gift from Papa, Iphone 99");
            } else {
                System.out.println("No Gift, you are a KID");
            }
        }

        //======================================================================
        System.out.println("\n===== EMPTY FOR LOOP =====");
        //======================================================================
        for (int emptyLoop = 0; emptyLoop < 10; emptyLoop++) {
            // Empty Body
        }

        //======================================================================
        System.out.println("\n===== VARIABLE DECLARED OUTSIDE LOOP =====");
        //======================================================================
        int outsideCounter = 10;
        for (; outsideCounter > 0; outsideCounter--) {
            System.out.println(outsideCounter);
        }

        //======================================================================
        System.out.println("\n===== LONG DATA TYPE =====");
        //======================================================================
        for (long longCounter = 1L; longCounter < 10; longCounter++) {
            System.out.println(longCounter);
        }

        //======================================================================
        System.out.println("\n===== FLOAT DATA TYPE =====");
        //======================================================================
        for (float floatCounter = 0.0f; floatCounter < 10.67; floatCounter++) {
            System.out.println("Hi, Float -> " + floatCounter);
        }

        //======================================================================
        System.out.println("\n===== 0 TO 10 (<=) =====");
        //======================================================================
        for (int counter1 = 0; counter1 <= 10; counter1++) {
            System.out.println(counter1);
        }

        //======================================================================
        System.out.println("\n===== 1 TO 10 (<=) =====");
        //======================================================================
        for (int counter2 = 1; counter2 <= 10; counter2++) {
            System.out.println(counter2);
        }

        //======================================================================
        System.out.println("\n===== 0 TO 9 (<) =====");
        //======================================================================
        for (int counter3 = 0; counter3 < 10; counter3++) {
            System.out.println(counter3);
        }

        //======================================================================
        System.out.println("\n===== PRE-INCREMENT =====");
        //======================================================================
        for (int counter4 = 0; counter4 < 10; ++counter4) {
            System.out.println(counter4);
        }

        //======================================================================
        System.out.println("\n===== ODD NUMBERS FROM 1 TO 50 =====");
        //======================================================================
        for (int oddCounter = 1; oddCounter <= 50; oddCounter++) {
            if (oddCounter % 2 != 0) {
                System.out.println("Odd => " + oddCounter);
            }
        }

        //======================================================================
        System.out.println("\n===== BREAK EXAMPLE =====");
        //======================================================================
        for (int breakCounter = 0; breakCounter < 50; breakCounter++) {
            if (breakCounter == 5) {
                break;
            }
            System.out.println(breakCounter);
        }

        System.out.println("End");

        //======================================================================
        System.out.println("\n===== CONTINUE EXAMPLE =====");
        //======================================================================
        int num = 10;
        for (int continueCounter = 0; continueCounter < num; continueCounter++) {
            if (continueCounter == 5) {
                continue;
            }
            System.out.println(continueCounter);
        }

        //======================================================================
        System.out.println("\n===== EVEN NUMBERS FROM 0 TO 50 =====");
        //======================================================================
        for (int evenCounter = 0; evenCounter <= 50; evenCounter++) {
            if (evenCounter % 2 != 0) {
                continue;
            }
            System.out.println(evenCounter);
        }
    }
}