package saturdayPractice06;

import java.util.Scanner;

public class AddingCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int random=0;
		for(;num!=0;num=num/10) {
			int digit=num%10;
			random=random*10+digit;
		}
		System.out.println("reverse:"+ random);
	}

}
