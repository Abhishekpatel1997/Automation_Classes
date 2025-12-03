package arrayprac1;

import java.util.HashSet;

public class DuplicateUsingHashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {10, 20, 30, 10, 40, 10, 20, 20, 50};
		
		HashSet unique=new HashSet<>();
		HashSet duplicate=new HashSet<>();
		
		 for(int num:arr) {
			 if(!unique.add(num)) {
				 duplicate.add(num); 
			 }
		 }
		 
		 System.out.println("Duplicate number:"+ duplicate);
	}

}
