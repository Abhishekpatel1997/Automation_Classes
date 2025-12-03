package saturdayPractice06;

import java.util.Scanner;

public class ReverseTheWord {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Write the sentance");
		String s=sc.nextLine();
		String[] a=s.split(" ");
		
		for(int i=0;i<a.length;i++)
		{
			String[] b=a[i].split("");
			for(int j=b.length-1;j>=0;j--) 
			{
				System.out.print(b[j]);
			}
			System.out.print(" ");
	    }
	}

}
