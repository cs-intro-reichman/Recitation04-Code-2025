public class ArrayUtils {
    public static boolean equalsArray(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {3, 2, 1};
        System.out.println("equalsArray(arr1, arr2): " + equalsArray(arr1, arr2));
        System.out.println("equalsArray(arr1, arr3): " + equalsArray(arr1, arr3));
    }
}
