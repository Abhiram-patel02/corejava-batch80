package com.loopingstatements;
//1.Write a Java program to check whether a given number is a palindrome or not.
import java.util.Scanner;
public class Whileloop {

	//public class Palindrome {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a number:");
	        int n = sc.nextInt();

	        int original = n;
	        int rev = 0;

	        while (n > 0) {
	            int rem = n % 10;
	            rev = rev * 10 + rem;
	            n = n / 10;
	        }

	        if (original == rev) {
	            System.out.println("Palindrome Number");
	        } else {
	            System.out.println("Not a Palindrome Number");
	        }

	        sc.close();
	    }
	}