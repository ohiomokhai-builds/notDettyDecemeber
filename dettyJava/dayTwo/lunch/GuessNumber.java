
public class GuessNumber {
	public static void main (String... args) {
  java.util.Scanner input = new java.util.Scanner(System.in);
  System.out.println("Hello there! You are in a guessing game to find the SECRET Number");
  
  System.out.print("Enter number: ");
  int number = input.nextInt();
  int count = 0;
  count++;
  int guessNumber = 25;
  
    if (number > guessNumber) {
        System.out.println("Guess too high");
    } else if (number < guessNumber) {
        System.out.println("Guess too low");
    } else if (number == guessNumber) {
        System.out.println("HURRAY! YOU GUESSED IT!!");
    }
  
  for (int counter = 0; counter < count; count++) {
    
      System.out.print("Enter number: ");
      number = input.nextInt();
      
      if (number > guessNumber){
        System.out.println("Guess too far from the secret Number!");
      } else if (number < guessNumber){
        System.out.println("Guess too low from the secret Number!");
      } else if (number == guessNumber) {
        System.out.println("HURRAY! YOU GUESSED IT!!");
        break;
        }
      }    
	}	
}

