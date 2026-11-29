package com.loopingstatements;
//count num from 1 to 100 which are divesiable by 3
public class Simplepr15 {

	public static void main(String[] args) {
        
		int n =100;
		int count = 0;
	for(int i =1;i<=n;i++) {
		if(i % 3 == 0){
			
			count ++;
			}
		
	}System.out.println("count of 1 to 100 than are devesible 3 = "+count);
	
	}

}
