package SepSat20_Practice;

import java.util.Scanner;

public class Forprac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=sc.nextInt();
		String[] arr=new String[size];

		System.out.println("Enter the value in array");
		for(int i=0;i<arr.length;i++) 
		{
			
			arr[i]=sc.nextLine();
			
		}
	}

}
