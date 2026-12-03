
public class NegativeElementCount {
	public static void main (String[] args) {

	int number [] = {2, 4, -9, 3, 90, -25, -2, 1, 0, -9};
	negativeElementCount(number);

  }
  
	public static void negativeElementCount(int [] number) {

	int negativeCounter = 0;
	for (int index = 0; index < number.length; index++) {
		if (number[index] < 0) {
			negativeCounter++;
			}
    }
	System.out.println("The number of negative number in an array is " + negativeCounter);
	  }
}

