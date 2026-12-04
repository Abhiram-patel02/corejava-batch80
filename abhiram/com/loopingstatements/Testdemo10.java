package com.loopingstatements;
//wap to print factorial of a given num using loops
import java.util.Scanner;
public class Testdemo10 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		int f = fact(n);
		System.out.println("factorial of given num :"+f);
		
	}
	
	static int fact(int n){
		int fact =1;
		
		for(int i = n;i>=1;i--) {
			fact = fact*i;         //5 4 3 2 1
		}
		return fact;
	}

}
