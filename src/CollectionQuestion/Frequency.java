package CollectionQuestion;

import java.util.HashMap;
import java.util.Map;

public class Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "java java python java c python";
		String[] words=text.split(" ");
		HashMap<String,Integer> wordCount=new HashMap<>();
		
		for(String word:words) {
			int count=wordCount.getOrDefault(word, 0);
			wordCount.put(word, count+1);
		}
		
		for(Map.Entry<String, Integer> x:wordCount.entrySet()) {
			System.out.println(x.getKey()+"="+x.getValue());
		}
		

	}

}
