package SepSat20_Practice;

import java.util.Scanner;

public class Prac1 {

	public static void main(String[] args) {
		
		int arr[]= {13,14,1715,35};
		System.out.println("Enter the number");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(num==arr[i]) {
				System.out.println("Number is present in the list:"+ arr[i]);
			}else {
				System.out.println("Number is not present:"+ arr[i]);
			}
		}

	}

}
