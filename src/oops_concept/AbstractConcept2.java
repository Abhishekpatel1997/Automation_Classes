package oops_concept;

abstract class car{
	public void car() 
	{
		System.out.println("Car is started");
	}
	abstract public void clutch();
	abstract public void accelerator();
	abstract public void gear();
	abstract public void breaks();
}


public class AbstractConcept2 extends car {

	public void clutch() {
		System.out.println("Clutch is applied");
	}
	
	public void accelerator() {
		System.out.println("Car is accelerated");
	}
	
	public void gear() {
		System.out.println("Gear has changed");
	}
	
	public void breaks() {
		System.out.println("Break is applied");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AbstractConcept2 ac=new AbstractConcept2();
		ac.car();
		ac.clutch();
		ac.accelerator();
		ac.gear();
		ac.breaks();
		
	}

}
