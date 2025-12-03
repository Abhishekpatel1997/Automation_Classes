package missleniousQuestions;

public class RemoveVowelsBetweenWords {

	public static void main(String[] args) {
		String s= "Automation makes life easier";
		String str[]=s.split("");
		String blank="";
		for(int i=0;i<str.length;i++) 
		{
			
			if(str[i].contains("a") || str[i].contains("e") || str[i].contains("i") || str[i].contains("o") || str[i].contains("u")) {
				continue;
			}else {
				blank=blank+str[i];
			}
		}
		
		System.out.println(blank);

	}

}
