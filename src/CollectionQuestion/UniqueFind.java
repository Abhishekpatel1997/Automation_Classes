package CollectionQuestion;

import java.util.HashMap;
import java.util.Map;

public class UniqueFind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1, 2, 3, 2, 4, 1, 5,5,7,6,6,6,5};
		Map<Integer,Integer> unique=new HashMap<>();
		for(int num:arr) {
			unique.put(num, unique.getOrDefault(num, 0)+1);
		}
		System.out.println("Unique values :");
		for(Map.Entry<Integer, Integer> x:unique.entrySet()) {
			if(x.getValue()==1) {
				System.out.print(x.getKey()+",");
			}
		}
		
	}

}
