package arrayprac1;

public class SpecialCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "//input#$gy7&*'username'";
		s=s.toLowerCase();
		String sp="";
		for(int i=0;i<s.length();i++)
		{
			if(!(s.charAt(i)>='a' &&  s.charAt(i)<='z')) {
				sp=sp+s.charAt(i);
			}
		}
		
		System.out.println(sp);
	}

}
