package SepSat20_Practice;

import java.util.Scanner;

public class ArraySorting {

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
		
		System.out.print("Original Array list is:");
		
		/*for(int arrlist:arr) {
			System.out.print(arrlist+" ");
		}*/
		
		for(int i=0;i<arr.length;i++) 
		{
			for(int k=i+1;k<arr.length;k++) 
			{
				if(arr[i]>arr[k])
				{
					int temp=arr[i];
					arr[i]=arr[k];
					arr[k]=temp;
				}
			}
		}
		
		System.out.println();
		
		System.out.print("After sorting in ascending order:");
		for(int sort:arr) {
			System.out.print(sort+" ");
		}
	}

}
