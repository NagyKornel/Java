import java.util.*;

public class FibonacciList {

    // The fibonacci sequence is a famous bit of mathematics,
    // and it happens to have a recursive definition.
    // The first two values in the sequence are 0 and 1 (essentially 2 base cases).
    // Each subsequent value is the sum of the previous two values,
    // so the whole sequence is: 0, 1, 1, 2, 3, 5, 8, 13, 21 and so on.
    // Define a fibonacci(n) method that
    // returns a list of the nth fibonacci numbers,
    // with n=0 representing the start of the sequence.
    // The method should be able to handle invalid input (e.g. negative numbers)
    // Example:
    // fibonacci(4) - > [0, 1, 1, 2]
    // fibonacci(10) - > [0, 1, 1, 2, 3, 5, 8, 13, 21, 33]
   

    public static void main(String[] args) {
        System.out.println(fibonacci(4));
    }
    public static List<Integer> fibonacci(int n) {
        List<Integer> numbers = new ArrayList<>();

        if (n < 0) {
            return null;
        }

        if (n == 0) {
            return numbers;
        }

        numbers.add(0);

        if (n == 1) {
            return numbers;
        }

        numbers.add(1);

        for (int i = 2; i < n; i++) {
            int next = numbers.get(i - 1) + numbers.get(i - 2);
            numbers.add(next);
        }

        return numbers;
    }
}