package java_program_classes1;

public class Doubt {

	int a; int b;
	 Doubt(int m1,int m2){
		 a=m1; b=m2;
	 }
	 
	 void method1() {
		 System.out.println(a+b);
	 }
	 
	 void method2() {
		 System.out.println(a*b);
	 }
	public static void main(String[] args) {
		
		Doubt db=new Doubt(5,9);
		db.method1(); db.method2();

	}

}
