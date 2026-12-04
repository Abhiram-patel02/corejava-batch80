package com.loopingstatements;
//wap of print factorial of given number using recursion ?

import java.util.Scanner;

//recursion : calling the method in side method will consider as recurshon.
public class Testlpdemo11 {
	
	
	static int fact(int n) {
		if (n==0 || n ==1) {
			return 1;
		}
		
		return n* fact (n-1);
	}
	
	
	
	

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		int f = fact(n);
		System.out.println("factorial of given num :"+f);
		
	

	}

}
