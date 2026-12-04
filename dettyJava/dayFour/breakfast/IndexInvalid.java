
import java.util.Arrays;

public class IndexInvalid {

	public static void main (String... args) {

	java.util.Scanner input = new java.util.Scanner(System.in);

	System.out.print("Enter the words seperated by spaces: ");

	String [] array = input.nextLine().split(" ");
	
	System.out.print("Enter value you want to find: ");
	String value = input.nextLine();
	
	indexInvalid(array, value);
	
	}
	
	public static void indexInvalid (String [] array, String value) {
	
	int invalid = -1;
	
	int invalidIndex = array.length-1;
	
	for (int index = 0; index < array.length; index++) {
	
	      if (!array [index].equals(value)) {
	          System.out.println(invalid);
	          break;
	        } 
	      }
	  }
}
