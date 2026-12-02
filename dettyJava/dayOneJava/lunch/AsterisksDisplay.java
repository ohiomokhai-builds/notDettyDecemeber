public class AsterisksDisplay {

    public static void main(String[] args) {

        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Hello there! You could always end the train of numbers with (22).\nHow many times do you want to enter a number? ");

        int numberPrompt = input.nextInt();

        if (numberPrompt <= 0) {
            System.out.println("Invalid number of inputs!");
            return;
        }

        int[] numberArray = new int[numberPrompt];

        int vanillaIndex = 0;

        System.out.print("Enter any number: ");
        int number = input.nextInt();

        while (number != 22 && vanillaIndex < numberArray.length) {

            if (number >= 15 || number <= 1) {
                System.out.println("Invalid Input! Enter a number between 1 and 15.");
                break;
            }

            numberArray[vanillaIndex] = number;

            vanillaIndex++;

            if (vanillaIndex < numberArray.length) {
                System.out.print("Enter any number: ");
                number = input.nextInt();
            }
        }

        if (number == 22) {
            System.out.println("YOU ARE LOGGED OUT");
        }

        for (int outerIndex = 0; outerIndex < vanillaIndex; outerIndex++) {

            for (int innerIndex = numberArray[outerIndex]; innerIndex > 0; innerIndex--) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
