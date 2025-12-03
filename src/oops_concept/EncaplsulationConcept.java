package oops_concept;

class Student{
	private int age;
	private String name;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
		if(name.length()<4 ||name.length()>10) {
			throw new RuntimeException("Name should be between 4 to 10 chracter");
		}
	}

	public void setAge(int age) 
	{
		this.age=age;
		if(age<18 || age>65) {
			throw new RuntimeException("Age should be between 18 to 65");
		}
    }
	
	public int getAge() {
		return age;
	}
}

public class EncaplsulationConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student st=new Student();
		st.setAge(19);
		System.out.println(st.getAge());	
		
		st.setName("Abhishek");
		System.out.println(st.getName());
		
	}

}
