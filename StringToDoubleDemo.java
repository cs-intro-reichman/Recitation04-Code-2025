// ...existing code...
public class StringToDoubleDemo {
    public static void main(String[] args) {
        System.out.println(stringToDouble("345"));        //345.0    
        System.out.println(stringToDouble("+234.6") + 1.3);         //235.9
        System.out.println(stringToDouble("-234.126"));        //-234.126
        System.out.println(stringToDouble("-.788"));        //-0.788
        System.out.println(stringToDouble("345.88"));        //345.88
        System.out.println(stringToDouble("765."));        //765.0
    }

    // First implementation
    public static double stringToDouble(String str) {
        String numStrNoSign = str;
        int sign = str.charAt(0) == '-' ? -1 : 1; // sign handle
        if (str.charAt(0) == '+' || str.charAt(0) == '-') {
            numStrNoSign = str.substring(1); // removing sign
        }
        int dotIndex = numStrNoSign.indexOf('.'); // finding dot
        if (dotIndex == -1) {
            // removing cases without dot
            return sign * (stringToInt(numStrNoSign) + 0.0);
        }
        double sum = 0;
        // sum before dot
        for (int i = 0; i < dotIndex; i++) {
            int digit = numStrNoSign.charAt(i) - '0';
            sum += digit * Math.pow(10, ((dotIndex - 1) - i));
        }
        // sum after dot
        for (int i = dotIndex + 1; i < numStrNoSign.length(); i++) {
            int digit = numStrNoSign.charAt(i) - '0';
            sum += digit * Math.pow(10, (dotIndex - i));
        }
        return sum * sign;
    }

    // Second implementation
    public static double stringToDoubleAlt(String str) {
        int dotIndex = str.indexOf('.'); // finding dot
        if (dotIndex == -1) {
            // removing cases without dot
            return stringToIntSign(str);
        }
        if (dotIndex == str.length() - 1) {
            // removing cases where dot is the last index
            return stringToIntSign(str.substring(0, str.length() - 1));
        }
        String wholeStr = str.substring(0, dotIndex);
        String decimalStr = str.substring(dotIndex + 1, str.length());
        int whole = stringToIntSign(wholeStr);
        int decimalInt = stringToIntSign(decimalStr);
        double decimal = Math.pow(10, -decimalStr.length()) * decimalInt;
        if (whole < 0) {
            return whole - decimal;
        }
        return whole + decimal;
    }

    // Helper: parses integer with sign
    public static int stringToIntSign(String str) {
        int sign = 1;
        int start = 0;
        if (str.length() > 0 && (str.charAt(0) == '-' || str.charAt(0) == '+')) {
            sign = str.charAt(0) == '-' ? -1 : 1;
            start = 1;
        }
        int num = 0;
        for (int i = start; i < str.length(); i++) {
            num = num * 10 + (str.charAt(i) - '0');
        }
        return num * sign;
    }

    // Helper: parses integer without sign
    public static int stringToInt(String str) {
        int num = 0;
        for (int i = 0; i < str.length(); i++) {
            num = num * 10 + (str.charAt(i) - '0');
        }
        return num;
    }
}
// ...existing code...
