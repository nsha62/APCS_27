/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] arr = new int[100];
		for(int x=0; x<arr.length-1; x++){
			arr[x] = (int)(Math.random()*99+1);
		}

		toStringArray(arr);
		System.out.println("------------------------");
		System.out.println(getArrayAverage(arr));
		System.out.println("------------------------");	
		System.out.println(getArrayMax(arr));
		System.out.println("------------------------");
		System.out.println(getArrayMin(arr));
		System.out.println("------------------------");

		
	}

	public static void toStringArray(int [] a){
		for(int x = 0; x < (a.length); x++){
			System.out.println(a[x]);
		}
	}

	public static int getArrayAverage(int [] a){
		int avg = 0;
		for(int x = 0; (x < a.length - 2); x+=2){
			avg = (int)(a[x] + a[x+1]/a.length);
		}
		return avg;
	}

	public static int getArrayMax(int [] a){
		int max = a[0];
		for(int x = 0; x < (a.length); x++){
			if(a[x] >= a[x + 1]){
			max = a[x + 1];
			return max;
			}
			
		}
		return max;
	}

	public static int getArrayMin(int [] a){
		int min = a[0];
		for(int x = 0; x < (a.length); x++){
			if(a[x] <= a[x+1]){
			min = a[x+1];
			return min;
			}
			
		}
		return min;
	}
}
