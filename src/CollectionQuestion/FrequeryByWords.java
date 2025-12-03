package CollectionQuestion;

import java.util.HashMap;
import java.util.Map;

public class FrequeryByWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String text="Jaaavapythonautomationtester";
		String[] ch=text.split("");
		Map<String,Integer> m=new HashMap<>();
		for(String word:ch) {
			int count=m.getOrDefault(word, 0);
			m.put(word, count+1);
		}
		for(Map.Entry<String, Integer> x:m.entrySet()) {
			System.out.println(x.getKey()+"="+x.getValue());
		}
		
	}

}
