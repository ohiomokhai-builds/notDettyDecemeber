
import java.util.Arrays;

public class ReverseArray {

	public static void main (String [] args) {

	int [] number = {1, 9, 2, 4, 7, 15, 33, 8, 2, 7};

	int backIndex = number.length-1;

	for (int index = 0; index < number.length; index++) {

		number [index] = number [backIndex];

		backIndex = backIndex - 1;

		}

	System.out.println(Arrays.toString(number));

	}
}
