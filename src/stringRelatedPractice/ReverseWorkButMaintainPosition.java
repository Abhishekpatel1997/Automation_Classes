package stringRelatedPractice;

public class ReverseWorkButMaintainPosition {

	public static void main(String args[]) {
		String s = "the Autotion engineer";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++)
		{
			String sh=str[i];
			char first=sh.charAt(sh.length()-1);
			char last=sh.charAt(0);
			String middle="";
			for(int j=1;j<sh.length()-1;j++)
			{
				middle=middle+sh.charAt(j);
			}
			
			System.out.print(first+middle+last);
			System.out.print(" ");
		}
		
		
	}
}
