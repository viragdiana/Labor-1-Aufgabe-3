import java.util.Arrays;

public class OperationsNumbers {
    public static int[] add(int[] a, int[] b) {
        int n = a.length;
        int[] result = new int[n + 1]; // +1 for possible carry
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = a[i] + b[i] + carry;
            result[i + 1] = sum % 10;
            carry = sum / 10;
        }

        result[0] = carry; // last carry

        // If no carry, skip the first 0
        if (result[0] == 0) {
            return Arrays.copyOfRange(result, 1, result.length);
        } else {
            return result;
        }
    }

    public static int[] subtract(int[] a, int[] b) {
        int n = a.length;
        int[] result = new int[n];
        int borrow = 0;

        for (int i = n - 1; i >= 0; i--) {
            int diff = a[i] - b[i] - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            result[i] = diff;
        }
        return result;
    }

    public static int[] multiply(int[] a, int digit) {
        int n = a.length;
        int[] result = new int[n + 1];
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int prod = a[i] * digit + carry;
            result[i + 1] = prod % 10;
            carry = prod / 10;
        }

        result[0] = carry;
        if (result[0] == 0) {
            return Arrays.copyOfRange(result, 1, result.length);
        } else {
            return result;
        }
    }

    public static int[] divide(int[] a, int divisor) {
        int n = a.length;
        int[] result = new int[n];
        int remainder = 0;

        for (int i = 0; i < n; i++) {
            int current = remainder * 10 + a[i];
            result[i] = current / divisor;
            remainder = current % divisor;
        }

        return result;
    }

}
