package saturdayPractice06;

import java.util.Scanner;

public class CountACharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Write your sentence");
		String s=sc.nextLine();
		s=s.toLowerCase();
		String[] arr=s.split("");
		int count=0;
		for(int i=0;i<arr.length;i++) 
		{
			String ch=arr[i];
			if(ch.equals("a")) 
			{
				count++;
			}
		}
		System.out.println(count);
		
	}

}
