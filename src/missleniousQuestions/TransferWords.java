package missleniousQuestions;

public class TransferWords {

	public static void main(String[] args) {
		String s= "The Automation test enginner";
		String[] str=s.split(" ");
		String blank="";
		for(int i=0; i<str.length;i++) {
			String ss=str[i];
			char first=ss.charAt(0);
			char last=ss.charAt(ss.length()-1);
			String middle="";
			for(int j=1;j<ss.length()-1;j++) {
				middle=middle+ss.charAt(j);
			}
			String result=last+middle+first;
			blank=blank+result+" ";
			
		}
		
		System.out.println("Final sentence :" + blank);
		

	}

}
