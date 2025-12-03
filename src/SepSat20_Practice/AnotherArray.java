package SepSat20_Practice;

import java.util.Scanner;

public class AnotherArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=sc.nextInt();
		int[] arr=new int[size];

		System.out.println("Enter the value in array");
		for(int i=0;i<arr.length;i++) 
		{
			
			arr[i]=sc.nextInt();
			
		}
		
		System.out.print("Array list is:");
		
		int sum=0;
		for(int arrlist:arr) {
			sum=sum+arrlist;
			System.out.print(arrlist+" ");
		}
		System.out.println();
		System.out.println("Sum of an array is:"+ sum);
		int avg=sum/arr.length;
		System.out.println("Average of an array is :"+ avg);
		
		
			
		
	}

}
