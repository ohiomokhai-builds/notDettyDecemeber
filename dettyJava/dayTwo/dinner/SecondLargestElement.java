
public class SecondLargestElement {

	static void secondLargestElement(int[] numberTwo) {

        if (numberTwo.length < 2) {
            System.out.println("Not enough elements");
        }

        int largestElement = numberTwo[0];
        int secondLargestElement = 0 ;

        for (int index = 1; index < numberTwo.length; index++) {
            if (numberTwo[index] > largestElement) {
                secondLargestElement = largestElement;
                largestElement = numberTwo[index];
            }
            else if (numberTwo[index] < largestElement && (secondLargestElement == 0 || numberTwo[index] > secondLargestElement)) {
                secondLargestElement = numberTwo[index];
            }
        }

        if (secondLargestElement != 0) {
            System.out.println("Second largest number: " + secondLargestElement);
        } else {
            System.out.println("No second-largest distinct value.");
        }
    }
}
