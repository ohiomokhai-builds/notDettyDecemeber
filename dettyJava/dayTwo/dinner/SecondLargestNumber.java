
public class SecondLargestNumber {

static void secondLargestElement(int [] numberOne) {

        if (numberOne.length < 2) {
            System.out.println("Not enough elements");
        }

        int largestElement = numberOne[0];
        int secondLargestElement = 0;

        for (int index = 1; index < numberOne.length; index++) {
            if (numberOne[index] > largestElement) {
                secondLargestElement = largestElement;
                largestElement = numberOne[index];
            }
            else if (numberOne[index] < largestElement && (secondLargestElement == 0 || numberOne[index] > secondLargestElement)) {
                secondLargestElement = numberOne[index];
            }
        }

        if (secondLargestElement != 0) {
            System.out.println("Second longest name: " + secondLargestElement);
        } else {
            System.out.println("No second-longest distinct length.");
        }
    }

}
