package java_program_classes1;

import java.util.Scanner;

public class Practice2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the integer");
		int num=sc.nextInt();
		int reverse=0;
		
		for(;num!=0;num=num/10) {
			int digit=num%10;
			reverse=reverse*10+digit;
		}
		System.out.println("Reverse of number is:" + reverse);
		
		System.out.println("Write a sentence");
		
		String s=sc.nextLine();
		
		String rs="";
		
		for(int i=s.length()-1;i>=0;i--) 
		{
			
			rs=rs+s.charAt(i);
		}
		System.out.println("Reverse of string:"+ rs);

	}

}
