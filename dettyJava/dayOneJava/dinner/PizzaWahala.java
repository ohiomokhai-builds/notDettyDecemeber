
import java.util.Scanner;

public class PizzaWahala {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String menu = """
        		ORDER MENU
                Pizza type          Number of Slices       Price per box
                1. Sapa size                 4                  2,500
                2. Small Money               6                  2,900
                3. Big boys                  8                  4,000
                4. Odogwu                   12                  5,200
                """;

        System.out.println(menu);

        System.out.print("Enter MENU number: ");
        int menuOrder = input.nextInt();

        System.out.print("Enter number of persons: ");
        int numberOfPeople = input.nextInt();

        int slicesPerBox = 0;
        int pricePerBox = 0;

        int numberOfBoxes = 0;
        int leftoverSlices = 0;
        int totalPrice = 0;

        switch (menuOrder) {

            case 1:
                slicesPerBox = 4;
                pricePerBox = 2500;
                break;

            case 2:
                slicesPerBox = 6;
                pricePerBox = 2900;
                break;

            case 3:
                slicesPerBox = 8;
                pricePerBox = 4000;
                break;

            case 4:
                slicesPerBox = 12;
                pricePerBox = 5200;
                break;

            default:
                System.out.println("Invalid Input!");
        }

        if (slicesPerBox != 0) {

            numberOfBoxes = numberOfPeople + 1 / slicesPerBox;

            if (numberOfPeople % slicesPerBox != 0) {
                numberOfBoxes++;
            }

            leftoverSlices = (numberOfBoxes * slicesPerBox) - numberOfPeople;

            totalPrice = numberOfBoxes * pricePerBox;

            System.out.println("Number of boxes to buy = " + numberOfBoxes);
            System.out.println("Number of leftover slices = " + leftoverSlices);
            System.out.println("Total price = " + totalPrice);
        }

    }
}
