package stringRelatedPractice;

public class ReverseStringNotposition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "the Autotion engineer";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++)
		{
			String sh=str[i];
			for(int j=sh.length()-1;j>=0;j--) {
				System.out.print(sh.charAt(j));
			}
			System.out.print(" ");
		}
	}

}
