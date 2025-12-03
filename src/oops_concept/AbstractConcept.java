package oops_concept;

abstract class First{

	public void school() {
		System.out.println("School started");
	}
	public abstract void periodFirst();
	public abstract void secondPeriod();
}

abstract class Period extends First{
	
	public void periodFirst() {
		System.out.println("First period is science");
	}
}

public class AbstractConcept extends Period{
	
	public void secondPeriod() {
		System.out.println("Second period is math");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AbstractConcept ac=new AbstractConcept();
		ac.school();
		ac.periodFirst();
		ac.secondPeriod();
	}

	

}
