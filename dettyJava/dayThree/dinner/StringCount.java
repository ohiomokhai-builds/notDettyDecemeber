
public class StringCount {

	public static void main (String... args) {

	java.util.Scanner input = new java.util.Scanner(System.in);

	System.out.print("Enter any word: ");

	String sentence = input.nextLine();

	String [] word = sentence.split(" ");

	int count = 1;

	for (int index = 0; index < word.length; index++){

		if (word[index].length() > 5){

			count++;

			}
		}

	System.out.println(count);

	}

}


