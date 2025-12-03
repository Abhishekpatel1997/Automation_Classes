package missleniousQuestions;

public class ReverseeveryEvenNumberWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="abhi assm learning automation testing";
		String blank="";
		String str[]=s.split(" ");
		
		
		for(int i=0;i<str.length;i++) 
		{
			
			if(i%2!=0) 
			{
				String sh = str[i];
	            String rev = "";
				for(int j=str[i].length()-1;j>=0;j--) 
				{
					
					
					rev=rev+ sh.charAt(j);
					
				}
				blank = blank + rev + " ";
				
			}else {
				System.out.print(" ");
				String sh1=str[i];
				blank=blank+sh1+" ";
				
			}
			
		}
		
		System.out.println(blank);
		
	}

}
