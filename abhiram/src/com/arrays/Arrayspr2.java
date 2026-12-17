package com.arrays;

import java.util.Arrays;

public class Arrayspr2 {
	
	static int []num= {22,33,44,55,66,77,88}; 
	// u must keep the array static to use in main method
    //otherwise u should create a object for it

	public static void main(String[] args) {
		
		System.out.println("Level 2: Basic array operations");
		  //to print all the values in array
	//System.out.println(Arrays.toString(num));
	
	    //print the sum of all numbers in an array		
//		int sum = 0;
//	  for(int i = 0;i<num.length ;i++ ) {
//		  sum=sum + num[i];
//	  }
//	  System.out.println(sum);
	  
//		int sum=0;
//		for(int i=0;i<num.length;i++) {//the average of all array elements
//             sum=sum+num[i];
//		}
//		double average = (double)sum/num.length;  
//		
//		System.out.println("avarage= "+average );
//       
		//Count how many even numbers are present in an array.
//		int count = 0;
//		for (int i=0;i<num.length;i++) {
//			if(num[i] % 2==0) {
//			count ++;
//			}	
//		}System.out.println(count);
	
		//Count how many odd numbers are present.	
//	int count = 0;
//	for (int i=0;i<num.length;i++) {
//		if(num[i]%2 != 0) {
//		count++;
//		}
//	}System.out.println("count of odd="+count);
		
		//Print only even numbers from an array.
//    	for(int i=0;i<num.length;i++) {
//    		if(i%2==0) {
//    			System.out.println(num[i]);		
//    	}
//			}
		
		//Print only odd numbers from an array.
       for (int i=0;i<num.length;i++) {
  	   if (i%2 != 0 ) {
    		   System.out.println(num[i]);
    	   }
      }

	}

}
-