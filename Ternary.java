
import java.util.Scanner;

public class Ternary {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The First Number: ");
        int num1 = input.nextInt();
        System.out.println("Enter Second Number: ");
        int num2 = input.nextInt();
        // if (num1 > num2) {
        //     System.out.println("The greter number is: " + num1);
        // } else {
        //     System.out.println("The Greater Number is: " + num2);
        // }

        int greater = num1 >num2 ? num1 : num2;
        System.out.println("The Greatest Number is: " + greater);
    }
}
