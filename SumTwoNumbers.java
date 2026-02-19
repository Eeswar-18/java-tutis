/ Program to add two numbers using user input
import java.util.Scanner;

public class SumTwoNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        // Arithmetic operation
        int sum = num1 + num2;

        // Output result
        System.out.println("Sum = " + sum);
    }
}