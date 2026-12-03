
import java.util.Arrays;
public class StringToArray {
	public static void main (String [] args) {
	java.util.Scanner input = new java.util.Scanner(System.in);
	System.out.print("Enter any words: ");
	String word = input.nextLine();
	stringToStringArray(word);
	}
	
	public static void stringToStringArray (String word) {
	  String [] array = word.split(" ");
	  System.out.println(Arrays.toString(array));
	}
}
