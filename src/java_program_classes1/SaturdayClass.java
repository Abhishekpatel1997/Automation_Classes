package java_program_classes1;

public class SaturdayClass {

	public static void main(String[] args) {
		String s= "Manas java and selenium classes";
		String[] a=s.split(" ");
		System.out.println("Length of array:"+ a.length);
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		
		System.out.println(" ");
		
		String s1= "Manas java and selenium classes";
		String[] a1=s1.split(" ");
		for(int i=a1.length-1;i>=0;i--) {
			System.out.print(a1[i]+" ");
		}
		
		System.out.println(" ");
		
		String s2="Manas";
		String[] a2=s2.split("");
		for(int i=a2.length-1;i>=0;i--) {
			System.out.print(a2[i]);
		}
		
		System.out.println(" ");
		
		
		String w= "Manas java and selenium classes xyz GSIT Bang";
		String[] b=w.split(" ");
		for(int i=0; i<b.length;i++)
		{
			if(b[i].length()>5 && b[i].contains("a")==false) {
				System.out.print(b[i]+" ");
			}
			else {
				continue;
			}
		}
		
		String w1= "Manas java and selenium classes xyz GSIT Bang";
		String[] b1=w1.split("");
		int count=0;
		for(int i=0;i<b1.length;i++) {
			if(b1[i].contains("a")) {
				count=count+1;
			}
			
		}
		System.out.println("Total number of a:"+ count);

	}

}
