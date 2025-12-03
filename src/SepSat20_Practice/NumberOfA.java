package SepSat20_Practice;

public class NumberOfA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Abhishek QA";
		s=s.toLowerCase();
		int a=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c=='a') {
				a++;
			}
		}
		System.out.println("Number of a:"+ a);
	}

}
