
public class LoveValidation {

    public static void main(String... args) {

        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter number of petals on your flower Timmy: ");
        int loverFlowerPetalsOne = input.nextInt();

        System.out.print("Enter number of petals on your flower Sarah: ");
        int loverFlowerPetalsTwo = input.nextInt();

        System.out.println(loveValidation(loverFlowerPetalsOne, loverFlowerPetalsTwo));

    }

    static boolean loveValidation(int loverFlowerPetalsOne, int loverFlowerPetalsTwo) {

        if (loverFlowerPetalsOne % 2 == 0 && loverFlowerPetalsTwo % 2 != 0) {
            return true;
        }
        else if (loverFlowerPetalsOne % 2 != 0 && loverFlowerPetalsTwo % 2 == 0) {
            return true;
        }
        else if (loverFlowerPetalsOne % 2 == 0 && loverFlowerPetalsTwo % 2 == 0) {
            return false;
        }
        else if (loverFlowerPetalsOne % 2 != 0 && loverFlowerPetalsTwo % 2 != 0) {
            return false;
        }
        else {
            return false;
        }
    }
}
