public class ArrayEqualityDemo {
    public static void main(String[] args) {
        int[] a = {7};
        int[] b = {7};
        System.out.println(a == b);        // false
        System.out.println(a[0] == b[0]);  // true
    }
}
