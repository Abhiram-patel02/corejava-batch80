package com.loopingstatements;
//write a program to find a perfect number or not
//what is perfect number which sum is equals to tis factors
//ex:123=6       true
//ex:1234714=28  true
import java.util.Scanner;
public class Testdemo9 {
	
	static boolean isperfect (int n) {
		boolean status = false ;
		int sum = 0;
		
		for(int i = 1;i<n;i++) {
			if(n%i == 0) {
				System.out.println(i);
				sum = sum +i;
			}
		}
		if(sum == n) {
			status = true;
		}
		 return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		boolean status=isperfect(n);
		if(status) {
			System.out.println("this num is perfect ");
		}else {
			System.out.println("this num is not perfect");
		}
		

	}

}
