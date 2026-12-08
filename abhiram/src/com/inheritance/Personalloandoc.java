package com.inheritance;
import java.util.Scanner;
public class Personalloandoc extends Loneinfo {
	
	static Scanner sc = new Scanner (System.in);
	
	void personalloandoc() {
		System.out.println("personol lone doc as been submeted ");
	}
	
	
	public static void main(String[] args) {
		System.out.println("wellcome to v cube persenol lone");
	    
		Personalloandoc p1 = new Personalloandoc();
		
		String name = p1.getcustomerName();
		int age = p1.getcustomerage();
		double balance = p1.getcustomerbalance();
		int ciblescore=p1.getcustomerciblescore();
		
		if (age >= 18 && age <=80 && balance >=1200000 &&(ciblescore>360 && ciblescore<=900)) {
			System.out.println(name +" you are eligible for personalloan");
			System.out.println("your lone rate of interest is :" + p1.getroi());
			p1.personalloandoc();
			}else{
				System.out.println("you are not eligible for this lone plz try next time");
			}
		}
	}
	


