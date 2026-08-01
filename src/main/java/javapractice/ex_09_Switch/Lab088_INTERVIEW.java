package javapractice.ex_09_Switch;

public class Lab088_INTERVIEW {
    public static void main(String[] args) {
        int a = 10;
        switch (a) {

        }
        System.out.println("===================================");
        char ch = 'A';
        switch (ch){
            case 65:
                System.out.println("Match ASCII");
                break;
            default:
                System.out.println("No Match");
        }

        System.out.println("===================================");


        boolean b = true;
//        switch (b) {
//        }
        System.out.println("===================================");
        long a11 = 30l;
        switch ((int) a11) {
        }
        System.out.println("===================================");
        switch (a) {
            case 98:
                System.out.println("98");
//            case 98:
//                System.out.println("98");
        }
        System.out.println("===================================");
        // in JDK > 13
        int itemCode  = 002;
        switch (itemCode){
            case 001 -> System.out.println("001");
            case 002 -> System.out.println("002");
            case 003 -> System.out.println("003");
            default -> System.out.println("Default");
        }
        System.out.println("===================================");
        int itemcode = 006;
        switch (itemcode){
            case 001,002,005:
                System.out.println("All of the them are Electronic Gadget");
                break;
            case 004,006,007:
                System.out.println("This is Mech");
                break;
            default:
                System.out.println("None");
        }
        System.out.println("===================================");
        int a1 = 11;
        switch (-1){
            default:
                System.out.println("Default");
                break;
            case -1:
                System.out.println("10");
                break;
            case 9:
                System.out.println("9");
                break;
        }
        System.out.println("===================================");

        char code = 'C';
        switch (code){
            default:
                System.out.println("Hellooooooo");
                // break
            case 'A':
                System.out.println("65");
                break;
            case 'B':
                System.out.println("66");
                break;
        }
        System.out.println("===================================");


    }




    }

