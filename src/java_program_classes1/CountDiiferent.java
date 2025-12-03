package java_program_classes1;

public class CountDiiferent {

	public static void main(String[] args) {
		String s= "Hello word 123";
		s=s.toLowerCase();		
		int countv=0;
		int countc=0;
		int countn=0;
		int counts=0;
		
		for(int i=0;i<s.length();i++) 
		{
			char ch=s.charAt(i);
			
			
			if(ch>='a' && ch<='z') 
			{
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') 
				{
					countv++;
				}else {
					countc++;
				}
			}else if(ch>='0' && ch<='9') 
			{
				countn++;
			}else if(ch==' ') 
			{
				counts++;
			}
			
			
			
		}
		System.out.println("Total number of string: "+ s.length());
		System.out.println("Total number of vowels: "+ countv);
		System.out.println("Total number of constant: "+ countc);
		System.out.println("Total number of space: "+ counts);
		System.out.println("Total number of integers: "+ countn);
	}

}
