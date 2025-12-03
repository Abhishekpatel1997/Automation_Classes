package saturdayPractice06;

import java.util.Scanner;

public class FirstUpperStringProblem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Write the sentance");
		String s=sc.nextLine();
		String[] a=s.split(" ");
		
		for(int i=0;i<a.length;i++)
		{
			String[] b=a[i].split("");
			for(int j=0;j<b.length;j++)
			{
				if(b[j]==b[0]) {
					System.out.print(b[j].toUpperCase());
				}else {
					System.out.print(b[j].toLowerCase());
				}
				
			}
			System.out.print(" ");

		}
		

	}

}
