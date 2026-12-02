package com.loopingstatements;
//wap to print factorial of a given numbers using recoursion..?
import java.util.Scanner;
//recoursion : calling the method inside method will consider as recoursion
public class Recoursion {
	
	static int fact(int n) {
		if (n == 0 || n == 1){
			return 1;
		}
		return n* fact(n-1);
	}

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	  System.out.println("entry a number ");
	  int n = sc.nextInt();
	  
	  int f = fact (n);
	  
	  System.out.println("factorial of given number ");
	  System.out.println("main method ended");
	}
	
	}
