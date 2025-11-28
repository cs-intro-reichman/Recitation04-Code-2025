public class SwapDemo {
    public static void main(String[] args) {
        // Swap with primitives
        int i = 111;
        int j = 222;
        swap(i, j);
        System.out.println("i : " +  i + ", j : " + j);
        // i : 111 , j : 222

        // Swap with array
        int[] nums = {111, 222};
        swap(nums, 0, 1);
        System.out.println("i : " +  nums[0] + ", j : " + nums[1]);
        // i : 222 , j : 111
    }

    public static void swap(int i, int j) {
        int temp = i;
        i = j;
        j = temp;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
