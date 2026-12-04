public class FibonacciNumbers {

    public static void main(String... args) {

        long firstNumber = 0;
        long secondNumber = 1;

        System.out.println("The First 100 Fibonacci Numbers:");

        for (int index = 1; index <= 100; index++) {

            System.out.printf("%d ", firstNumber);

            long nextNumber = firstNumber + secondNumber;

            firstNumber = secondNumber;
            secondNumber = nextNumber;
        }
    }
}
