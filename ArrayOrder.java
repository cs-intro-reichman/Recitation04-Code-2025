public class ArrayOrder {
    public static boolean isInAscendingOrder(int[] arr) {
        if (arr.length <= 1) {
            return true;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isInDescendingOrder(int[] arr) {
        if (arr.length <= 1) {
            return true;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSorted(int[] arr) {
        return isInAscendingOrder(arr) || isInDescendingOrder(arr);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        System.out.println("isInAscendingOrder: " + isInAscendingOrder(arr));
        System.out.println("isInDescendingOrder: " + isInDescendingOrder(arr));
        System.out.println("isSorted: " + isSorted(arr));
    }
}
