public class BackToSenderLogistics {

  public static void main (String... args) {

  java.util.Scanner input = new java.util.Scanner(System.in);
  
  System.out.print("Enter number of delivery: ");
  
  int delivery = input.nextInt();

  System.out.println(backToSenderLogistics(delivery));
  
  }

  static int backToSenderLogistics (int delivery) {
  
    int amountPerParcelOne = 160;
    int amountPerParcelTwo = 200;
    int amountPerParcelThree = 250;
    int amountPerParcelFour = 500;
    
    int basePay = 5000;
  
    if (delivery < 50) {
    return delivery * amountPerParcelOne + basePay; 
    } else if ( delivery >= 50 && delivery <= 59) {
    return delivery * amountPerParcelTwo + basePay;
    } else if (delivery >= 60 && delivery <= 69) {
    return delivery * amountPerParcelThree + basePay;
    } else {
    return delivery * amountPerParcelFour + basePay;
    }
    
  }

}
