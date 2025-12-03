package java_program_classes1;

public class AssesmentString1 {

	public static void main(String[] args) {
		String a="abcdef";
		String b="xyz1234";
		String c="abcxy";
		
		//Question 1
		if(a.length()>c.length() && a.length()<b.length()) {
			System.out.println( "Test 1: Pass : - Length of a is greater than c but less than b");
		}
		else {
			System.out.println("Test 1: Fail :-A is not greater than c");
		}
		
		
		//Question 2
		if(!a.equals(b) || !a.equals(c)) {
			System.out.println("Test 2 Pass: - A variable is not same as b or c");
		}
		else {
			System.out.println("Test 2 Pass: -  A variable is equal to b or c");
		}
		
		
		//Question 3
		if(c.equalsIgnoreCase(a)) {
			System.out.println("Test 3: Pass: -C variable equal to A variable");
		}else
		{
			System.out.println("Test 3: Fail: -C variable in not equal to A variable even after irrespective of case");
		}
		
		
		//Question 4
		if(a.contains("cd") && !a.contains("xy")) {
			System.out.println("Test 4 Pass: -A variable contain cd not xy");
		}else
		{
			System.out.println("Test 4 fail: - A variable contain xy not cd");
		}
		
		
		//Question 5
		String B=b.toUpperCase();
		if(B.contains("Z") && !B.contains("z")) {
			System.out.println("Test 5 Pass: - B variable contain 'Z' NOT 'z' "  );
		}else {
			System.out.println("Test 5 Fail: - B variable contain 'z' NOT 'Z' ");
		}
		
	}

}
