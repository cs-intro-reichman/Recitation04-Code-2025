public class ArrayMapDemo {
    public static int[] mapIntoCubed(int[] arr) {
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = arr[i] * arr[i] * arr[i];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] cubed = mapIntoCubed(arr);
        for (int val : cubed) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
