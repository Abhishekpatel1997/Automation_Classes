package CollectionQuestion;

import java.util.HashSet;
import java.util.Set;

public class DuplicateRemove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1, 2, 3, 2, 4, 1, 5,5,7,6,6,6,5};
		Set<Integer> s=new HashSet<>();
		Set<Integer> duplicate=new HashSet<>();
		for(int i=0;i<arr.length;i++) 
		{
			
			if(!s.add(arr[i])) {
				duplicate.add(arr[i]);
			}
		}
		
		System.out.println(duplicate);
		System.out.println(s);
		
		

	}

}
