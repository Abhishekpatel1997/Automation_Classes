package saturdayPractice06;

import java.util.Scanner;

public class CodeOne {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int random=1;
		for(int i=num;i>=1;i--) {
			random=random*i;
		}
		System.out.println("Factorial is:"+ random);

	}
	
}
