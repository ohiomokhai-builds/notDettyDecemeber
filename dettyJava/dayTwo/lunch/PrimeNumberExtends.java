public class PrimeNumberExtends {

    public static void main(String... args) {

        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter any positive integer: ");
        int number = input.nextInt();

        System.out.println("Prime numbers:");

        for (int index = 2; index <= number; index++) {

            int factorCount = 0;

            for (int factor = 1; factor <= index; factor++) {

                if (index % factor == 0) {
                    factorCount++;
                }
            }

            if (factorCount == 2) {
                System.out.print(index + " ");
            }
        }
    }
}
