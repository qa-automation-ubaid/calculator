package day3;

import java.util.Scanner;

public class Calctulator {

	public static void main(String[] args)
	{
		System.out.println("Enter the first number");
		Scanner scanner = new Scanner(System.in); // Using scanner class to get input from users
		double num1 = scanner.nextDouble();
		System.out.println(num1);

		System.out.println("Enter the second number");
		double num2 = scanner.nextDouble();
		System.out.println(num2);

		System.out.println("chooose the operation");
		System.out.println("1 addition");
		System.out.println("2 subtraction");
		System.out.println("3 multiply");
		System.out.println("4 division");

		int choice = scanner.nextInt();
		System.out.println(choice);

		if (choice == 1) {
			System.out.println("Result " + (num1 + num2));
		} else if (choice == 2) {
			System.out.println("Result " + (num1 - num2));
		}

		else if (choice == 3) {
			System.out.println("Result " + (num1 * num2));
		} else if (choice == 4)
			if (num2 != 0) {

				System.out.println("Result " + (num1 / num2));
			} else {
				System.out.println("cannot divide by zero");
			}
		else {
			System.out.println("invalid choice");
		}
	}

}
 