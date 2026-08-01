package javapractice.ex_05_TypeCasting;

public class Lab058_TypeCasting {
    public static void main(String[] args) {

        byte b = 10;
        int a = b; // widening ->  implcit
        int a1 = (int)b; // widening ->  explicit


        long phone = 987654321l;
//        short s = phone; // Narrowing - implicit.
        short s1 = (short) phone; // Narrowing - Explicit.

        char ch = 'A';
        int ascii = ch; // Widening

        int num = 66; // Narrow
        char letter = (char) num;

        int course = 100;
        float NSRT_GST = 18.45f;
////        int total = course+ NSRT_GST; // Narrowing - Implicit.
//        int total = course+ (int)NSRT_GST; // Narrowing - Explicit.
//        System.out.println(total);

        float total2 = course+ NSRT_GST; // widening  - Implicit
        float total3 = (float) course+ NSRT_GST; // widening  - Explicit
        System.out.println(total2);


    }
}
