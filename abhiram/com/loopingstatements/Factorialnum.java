package com.loopingstatements;
//wap to print factorial of given num using for loop...?
//input :5
//out put :5*4*3*2*1=120
import java.util.Scanner;
public class Factorialnum {

	public static void main(String[] args) {
		System.out.println("main method started");
		//reccording the elements from console we use scanner class
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();    //pass the value to the method
		int f = fact(n);
		System.out.println("factporial of given num is :"+f);
		
		System.out.println("main method ended");
	}
	 static int fact(int n) {
		int fact =1;
		
		for (int i = n;i>=1;i--) {
			fact = fact *i;//5*4=20*2=120*1=120
		}
		return fact;
	}

}
