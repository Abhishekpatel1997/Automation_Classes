package stringRelatedPractice;

import java.util.HashMap;
import java.util.Map;

public class PrintContinousCharacterCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= "aaabbccccdde";
		HashMap<Character,Integer> map=new HashMap<>();
		int count=1;
		
		for(int i=1;i<s.length();i++) {
			
			if(s.charAt(i)==s.charAt(i-1)) {
				count++;
			}else {
				char digit=s.charAt(i-1);
	    		map.put(digit,Math.max(map.getOrDefault(digit,0), count));
	    		count=1;
			}
			
			
		}
		char last=s.charAt(s.length()-1);
		map.put(last,Math.max(map.getOrDefault(last, 0), count));
		
		for(Map.Entry<Character, Integer> x:map.entrySet()) {
			System.out.print(x.getKey()+""+x.getValue());
		}
		
	}

}
