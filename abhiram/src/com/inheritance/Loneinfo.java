package com.inheritance;
import java.util.Scanner;
public class Loneinfo {
	
	static Scanner  sc = new Scanner(System.in);  
	
	String getcustomerName(){
		System.out.println("enter your name");
		String name= sc.next();
		return name;
	}
	int getcustomerage(){
		System.out.println("enter your age");
		int age = sc.nextInt();
		return age;
	}
	double getcustomerbalance() {
		System.out.println("enter your balance");
		double balance = sc.nextDouble();
		return balance;
	}
	int getcustomerciblescore() {
		System.out.println("enter your ciblescore");
		int ciblescore = sc.nextInt();
				return ciblescore;
	}
	double getroi() {
		System.out.println("valid cibil");
		double roi = 14.0;
		
		int ciblescore = getcustomerciblescore();
		
		if(ciblescore >=750 && ciblescore <=900) {
			System.out.println("your cibile is exelint");
			roi =roi -5.0;
		}else if (ciblescore >=700 && ciblescore <=750) {
			System.out.println("your cibile is good");
			roi =roi-4.0;
		}else if(ciblescore >=650 && ciblescore <700) {
			System.out.println("your cible is avarage");
			roi = roi-3.0;
		}else if (ciblescore >=300 && ciblescore <650) {
			System.out.println("your cible is in risky");
			roi =roi-1.0;
		}else {
			System.out.println("invalid cibil");
		}
		return roi;
	}


	
}
