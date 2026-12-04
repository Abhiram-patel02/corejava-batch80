package com.loopingstatements;

import java.util.Scanner;

//factors of given num
public class Testdemo8 {
	
	void factor(int n) {
		for (int i = 1;i<n;i++) {
			if (n % i == 0) {
				System.out.println(i );
			}
		}System.out.println(n);
	}

	 void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("whic num u want factors");
		int n = sc.nextInt();
		factor(n);
			
	}

}
