public class Maths {
    public int sum(int a, int b) {
        return a + b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public boolean isEven(int a) {
        return a % 2 == 0;
    }

    public int countEvenNumbers(int[] values) {
        int count = 0;
        for (int v : values) {
            if (v % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
