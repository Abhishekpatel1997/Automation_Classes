package code_writing_practice_exa;

    class Aa{
	
	public void M1(int a, int b) {
		System.out.println(a+b);
	}
	
	public void M1(int a, int b, int c) {
		System.out.println(a+b+c);
	}
	
	public void M1(double a, double b) {
		System.out.println(a+b);
	}
	
	
}
    
    class B extends Aa{
    	public void M1(double a, double b) {
    		System.out.println(a*b);
    	}
    	
    	public void M4() {
    		System.out.println("Checking....");
    	}
    }
public class MethodOverLoadingExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aa obj=new Aa();
		obj.M1(5, 9);
		obj.M1(9.7,7.7);
		obj.M1(5, 9, 7);
		
		Aa o2=new B();
		o2.M1(5.5, 5.5);
		
		B o3=new B();
		o3.M1(4.5, 5.5);
		
		o3.M4();
		o2.M1(6, 6);
		
		o3.M1(12, 12);
		
		
	}

}
