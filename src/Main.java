import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] a = {1, 3, 0, 0, 0, 0, 0, 0, 0};
        int[] b = {8, 7, 0, 0, 0, 0, 0, 0, 0};

        System.out.println("Addition: " + Arrays.toString(OperationsNumbers.add(a, b)));

        int[] c = {8, 3, 0, 0, 0, 0, 0, 0, 0};
        int[] d = {5, 4, 0, 0, 0, 0, 0, 0, 0};
        System.out.println("Subtraktion: " + Arrays.toString(OperationsNumbers.subtract(c, d)));

        int[] e = {2, 3, 6, 0, 0, 0, 0, 0, 0};
        System.out.println("Multiplikation: " + Arrays.toString(OperationsNumbers.multiply(e, 2)));

        System.out.println("Division: " + Arrays.toString(OperationsNumbers.divide(e, 2)));
    }
}