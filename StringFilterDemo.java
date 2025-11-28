public class StringFilterDemo {
    public static String[] filterStringsBigger3(String[] arr) {
        String[] res = new String[countBiggerThan3(arr)];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= 3) {
                res[index] = arr[i];
                index++;
            }
        }
        return res;
    }

    public static int countBiggerThan3(String[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= 3) {
                count++;
            }
        }
        return count;
    }

    public static String[] filterStringsBiggerN(String[] arr, int n) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= n) {
                count++;
            }
        }
        int index = 0;
        String[] res = new String[count];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= n) {
                res[index++] = arr[i];
            }
        }
        return res;
    }

    public static String[] filterStringsBiggerThan(String[] arr, int n) {
        String[] res = new String[countBiggerThan(arr, n)];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= n) {
                res[index++] = arr[i];
            }
        }
        return res;
    }

    public static int countBiggerThan(String[] arr, int n) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() >= n) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String[] arr = {"hi", "hello", "a", "world", "ok", "yes"};
        String[] res3 = filterStringsBigger3(arr);
        System.out.print("filterStringsBigger3: ");
        for (String s : res3) System.out.print(s + " ");
        System.out.println();

        String[] resN = filterStringsBiggerN(arr, 4);
        System.out.print("filterStringsBiggerN (n=4): ");
        for (String s : resN) System.out.print(s + " ");
        System.out.println();

        String[] resThan = filterStringsBiggerThan(arr, 2);
        System.out.print("filterStringsBiggerThan (n=2): ");
        for (String s : resThan) System.out.print(s + " ");
        System.out.println();
    }
}
