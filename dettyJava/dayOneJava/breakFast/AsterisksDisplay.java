
public class AsterisksDisplay {

	public static void main (String[] args) {

	java.util.Scanner input = new java.util.Scanner(System.in);

	System.out.print("Enter any number: ");

	int number = input.nextInt();

	int count = 0;

	int vanillaIndex= 0;

	int [] numberArray = new int [count];


	while (number != 22) {

	numberArray [vanillaIndex] = number;

	System.out.print("Enter any number: ");

        int number = input.nextInt();

	count++;

	index++;

	}

	for (int outerIndex = 0; outerIndex < numberArray.length; outerIndex++) {

		for (int innerIndex = numberArray[outerIndex]; index > 0; innerIndex--) {
			System.out.print("*");
			}
		System.out.println();
		}
	}
}
