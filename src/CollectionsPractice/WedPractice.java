package CollectionsPractice;

import java.util.Scanner;

public class WedPractice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the count");
		int num=sc.nextInt();
		int start1=0;
		int start2=1;
		System.out.print("Fibonaci series is :"+start1+","+start2+",");
		for(int i=1;i<=num-2;i++) {
			int number3=start1+start2;
			System.out.print(number3+",");
			start1=start2;
			start2=number3;
		}
		
		
	}

}
