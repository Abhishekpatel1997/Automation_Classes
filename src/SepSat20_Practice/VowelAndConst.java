package SepSat20_Practice;

public class VowelAndConst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Abhishek Patel";
		s=s.toLowerCase();
		int vowel=0;
		int constant=0;
		for(int i=0;i<s.length();i++) 
		{
			char c=s.charAt(i);
			if(c>='a' && c<='z') {
				if(c=='a' || c=='e' || c=='i' || c=='o' ||c=='u' ) {
					vowel++;
				}else {
					constant++;
				}
		    }
		}
		System.out.println(vowel);
		System.out.println(constant);
	}

}
