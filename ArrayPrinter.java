public class ArrayPrinter {
    public static void printArray(int[] array) {
        System.out.print('{');
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            char c = i != array.length - 1 ? ',' : '}';
            System.out.print(c);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        printArray(arr);
    }
}
