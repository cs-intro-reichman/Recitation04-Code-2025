public class ArrayMax {
    public static int maxElement(int[] arr) {
        int result = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            result = Math.max(arr[i], result);
        }
        return result;
    }

    public static int minElement(int[] arr) {
        int result = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            result = Math.min(arr[i], result);
        }
        return result;
    }

    public static int indexOfMaxElement(int[] arr) {
        int index = -1;
        int result = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > result) {
                result = arr[i];
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        System.out.println("maxElement: " + maxElement(arr));
        System.out.println("minElement: " + minElement(arr));
        System.out.println("indexOfMaxElement: " + indexOfMaxElement(arr));
    }
}
