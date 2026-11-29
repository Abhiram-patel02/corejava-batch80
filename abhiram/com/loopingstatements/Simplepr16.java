package com.loopingstatements;
//find the sum of the factor of num 12
//factor = 12->1,2,3,4,6,12
public class Simplepr16 {

	public static void main(String[] args) {
		int n = 12;
		int sum = 0;
		for(int i = 1;i<=n;i++) {
			if(n%i==0) {
				sum = sum +i;
			}
		}System.out.println(sum);

	}

}
