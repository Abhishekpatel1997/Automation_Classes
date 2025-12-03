package java_program_classes1;

public class Fibonacci1 {

	public static void main(String[] args) {
		
		
		String s= "Java is fun";
		String[] a=s.split(" ");
		
		String[] x=a[0].split("");
		for(int i=x.length-1;i>=0;i--) {
			System.out.print(x[i]);
		}
		
		System.out.print(" ");
		
		String[] y=a[1].split("");
		for(int j=y.length-1;j>=0;j--) {
			System.out.print(y[j]);
		}
		
		System.out.print(" ");
		
		String[] z=a[2].split("");
		for(int k=z.length-1;k>=0;k--) {
			System.out.print(z[k]);
		}
		

	}

}
