package java_program_classes1;

public class Class_access_check {

	static int i=10; 
	public static int j=20;
	private static int k=30;
	protected static int l=40;
	static String s="Koyal";
	public static String a="Abhishek";
	private static String b="gola";
	protected static String c="booboo";
	
	
	int aa=11;
	public int ba=21;
	private int cc=33;
	protected int dd=45;
	String ss="Koyal";
	public String jj="Abhi";
	protected String hg="Booboo";
	private String lk="labb";
	public static void main(String[] args) {
		System.out.println(i+j+k+l);
		System.out.println(s+a+b+c);
		
		Class_access_check ca=new Class_access_check();
		System.out.println(ca.aa*ca.ba*ca.cc*ca.dd+ca.hg+ca.jj+ca.lk+ca.ss);

	}

}
