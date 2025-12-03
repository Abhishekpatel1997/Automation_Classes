package java_program_classes1;

public class Reverse1 {

	public static void main(String[] args) {
		String s= "Java is fun";
		String[] a=s.split(" ");
		
		for(int i=0;i<a.length;i++) {
			String[] b=a[i].split("");
			for(int j=b.length-1;j>=0;j--) {
				System.out.print(b[j]);
			}
			System.out.print(" ");
		}

	}

}
