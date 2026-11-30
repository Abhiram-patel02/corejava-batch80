package com.loopingstatements;
import java.util.Scanner;
public class Whileloop2 {
	//public class StrongNumber {

		public static void main(String[] args) {

			Scanner sc = new Scanner(System.in);

			System.out.print("Enter a number:");
			int n = sc.nextInt();

			int original = n;
			int sum = 0;

			while (n > 0) {

				int digit = n % 10;

				int factorial = 1;

				for (int i = digit; i >= 1; i--) {
					factorial = factorial * i;
				}

				sum = sum + factorial;

				n = n / 10;
			}

			if (sum == original) {
				System.out.println("Strong Number");
			} else {
				System.out.println("Not a Strong Number");
			}

			
		}
	}

