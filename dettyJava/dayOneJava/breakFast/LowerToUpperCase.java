
public class LowerToUpperCase {

	public static void main (String... args) {

	java.util.Scanner input = new java.util.Scanner(System.in);

	System.out.print("Enter any word: ");

	String word = input.nextLine();
	
	System.out.println(lowerCaseConversion(word));

	}

	static String lowerCaseConversion (String word) {

	String newUpperCase = "";
	
	char[] upperCase = {
    'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
    'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
    };

  char[] lowerCase = {
    'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
    'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'
    };


	for (int index = 0; index < word.length(); index++) {
        
        char letter = word.charAt(index);
        
		for (int indexTwo = 0; indexTwo < lowerCase.length; indexTwo++) {

				if (letter == lowerCase[indexTwo]) {
					letter = upperCase[indexTwo];
					break;
				}

			}

			newUpperCase = newUpperCase + letter;
		}

	return newUpperCase;

	}

}
