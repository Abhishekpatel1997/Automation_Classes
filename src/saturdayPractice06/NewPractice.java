package saturdayPractice06;

import java.util.Scanner;

public class NewPractice {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		Boolean isPrime=true;
		
		if(num<=1) 
		{
			System.out.println("This is not an prime number");
		}else 
		{
			for(int i=2;i<num;i++) 
			{
				if(num%i==0) {
				isPrime=false;
				break;
				}
			}
		}
		
		if(isPrime==true) {
			System.out.println("This is a prime number:" + num);
		}else {
			System.out.println("This is not an prime number:"+ num);
		}
	}

}
