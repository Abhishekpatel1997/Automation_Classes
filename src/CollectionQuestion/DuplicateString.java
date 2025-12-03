package CollectionQuestion;

import java.util.HashSet;
import java.util.Set;

public class DuplicateString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] s= {"Rahul", "Amit", "Rahul", "Ankit", "Amit"};
		Set<String> duplicate= new HashSet<>();
		Set<String> u= new HashSet<>();
		for(String m:s) {
			if(!u.add(m)) {
				duplicate.add(m);
			}
		}
		System.out.println(duplicate);
		
		

	}

}
