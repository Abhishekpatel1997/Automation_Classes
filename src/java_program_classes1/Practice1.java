package java_program_classes1;

public class Practice1 {

	public static void main(String[] args) {
		String s1= "Dalad";
		String blank="";
		
		System.out.println("Without reversing: " + s1.toLowerCase());
		
		String[] a=s1.split("");
		for(int i=a.length-1;i>=0;i--)
		{
			blank=blank+a[i];
		}
		
		if(s1.equalsIgnoreCase(blank)) {
			System.out.println("This is a Palindrome: " + blank.toLowerCase());
		}else {
			System.out.println("This is not a Palindrome");
		}
		
		String s2="Adda";
		String b="";
		for(int i=s2.length()-1;i>=0;i--) {
			char ch=s2.charAt(i);
			b=b+ch;
		}
		if(b.equalsIgnoreCase(s2)) {
			System.out.println("This is palindrome");
		}else {
			System.out.println("This is not a palindrome");
		}
		

	}

}
