package java_program_classes1;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Write a sentence");
		String s=sc.nextLine();
		String rs="";
		
		for(int i=s.length()-1;i>=0;i--) 
		{
			
			rs=rs+s.charAt(i);
		}
		System.out.println("Reverse of string:"+ rs);
		
		System.out.println("Write your next sentence");
		
		String s1=sc.nextLine();
		String[] st=s1.split(" ");
		for(int j=0;j<st.length;j++) {
			String[] ist=st[j].split("");
			for(int k=ist.length-1;k>=0;k--) {
				System.out.print(ist[k]);
			}
			System.out.print(" ");
		}
		
		System.out.println(" ");
		
		
		
		
		
		
		//Reverse integer
		System.out.println("Enter the integer");
		int num=sc.nextInt();
		int reverse=0;
		
		for(;num!=0;num=num/10) {
			int digit=num%10;
			reverse=reverse*10+digit;
		}
		System.out.println("Reverse of number is:" + reverse);
		
	}

}
