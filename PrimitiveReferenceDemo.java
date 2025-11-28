public class PrimitiveReferenceDemo {
    public static void main(String[] args) {
        // Primitive assignment
        int a = 7;
        int b = a;
        a = 8;
        System.out.println(b); // Prints 7

        // Reference assignment
        int[] arrA = {7};
        int[] arrB = arrA;
        arrA[0] = 8;
        System.out.println(arrB[0]); // Prints 8
    }
}
