public class StringToIntDemo {
    public static int stringToInt(String str) {
        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            int digit = str.charAt(i) - '0';
            sum += digit * Math.pow(10, ((str.length() - 1) - i));
        }
        return sum;
    }

    public static int stringToIntAlt(String str) {
        int res = 0;
        int digit;
        for (int i = 0; i < str.length(); i++) {
            digit = str.charAt(i) - '0';
            res = res * 10 + digit;
        }
        return res;
    }

    public static int stringToIntSign(String str) {
        int sign = str.charAt(0) == '-' ? -1 : 1;
        String noSignStr = str;
        if (str.charAt(0) == '+' || str.charAt(0) == '-') {
            noSignStr = str.substring(1);
        }
        return stringToIntAlt(noSignStr) * sign;
    }

    public static void main(String[] args) {
        System.out.println("stringToInt(\"1234\"): " + stringToInt("1234"));
        System.out.println("stringToIntAlt(\"5678\"): " + stringToIntAlt("5678"));
        System.out.println("stringToIntSign(\"-42\"): " + stringToIntSign("-42"));
        System.out.println("stringToIntSign(\"+99\"): " + stringToIntSign("+99"));
    }
}
