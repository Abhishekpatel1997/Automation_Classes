package missleniousQuestions;

public class DuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= "Amaaazzzooon automation";
		s=s.toLowerCase();
		String[] str=s.split("");
		String dup="";
		String blank="";
		for(int i=0;i<str.length;i++) 
		{
			int num=0;
			for(int j=0;j<str.length;j++) 
			{
				if(str[i].contains(str[j])) {
					num++;
				}
			}
			
			if(num>1 && !dup.contains(str[i]) && !str[i].equals(" ")) {
				System.out.println(str[i]+"="+ num);
				dup=dup+str[i];
			}
			
			if(num==1 && !str[i].equals(" ")) {
				blank=blank+str[i];
				System.out.println(str[i]+"="+ num);
			
			
			}
		}
		System.out.println("Unique character :"+ blank);
		System.out.println("Duplicate characters are :" + dup);
	}

}
