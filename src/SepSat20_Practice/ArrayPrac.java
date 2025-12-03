package SepSat20_Practice;

import java.util.Scanner;

public class ArrayPrac {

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
		for(int list:arr) {
			
			sum=sum+list;
			System.out.print(list+" ");
			
		}
		System.out.println();
		System.out.println("Sum of an array is:"+sum); //sum of an array
		System.out.println();
		
		System.out.println("Reverse of an array is:"); // reverse of an array
		for(int j=arr.length-1;j>=0;j--) {
			System.out.print( arr[j]+" ");
		}
		

	}

}
