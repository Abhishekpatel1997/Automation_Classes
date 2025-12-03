package code_writing_practice_exa;

import java.util.Scanner;

public class ExampleWritingCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks");
		int marks=sc.nextInt();
		
		if(marks>=90) {
			System.out.println("Grade A :" + marks);
		}else if(marks<90 && marks>70) {
			System.out.println("Grade B :"+ marks);
		}else if(marks<70 && marks>40) {
			System.out.println("Grade C :"+ marks);
		}else if(marks<40 && marks>=0){
			System.out.println("Failed :"+ marks);
		}else {
			System.out.println("Invalid input");
		}
		
		String a="Abhi";
		String b="koyal";
		System.out.println(a.equals(b));
		System.out.println(a.contains("i"));
		
		
	}

}
