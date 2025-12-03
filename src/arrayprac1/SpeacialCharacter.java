package arrayprac1;

import java.util.Scanner;

public class SpeacialCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String s2=s.replace('a', '@').replace('e', '3');
		System.out.println(s2);
		
	}

}
