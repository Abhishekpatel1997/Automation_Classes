package CollectionQuestion;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FrequecyMost {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="22233333662222999997899";
	    LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
	    int count=1;
	    for(int i=1;i<s.length();i++) 
	    {
	    	if(s.charAt(i)==s.charAt(i-1)) {
	    		count++;
	    	}else 
	    	{
	    		char digit=s.charAt(i-1);
	    		map.put(digit,Math.max(map.getOrDefault(digit,0), count));
	    		count=1;
	    	}
	    }
	    
	    char lastDigit=s.charAt(s.length()-1);
	    map.put(lastDigit,Math.max(map.getOrDefault(lastDigit,0), count));
	    
	    for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
	}

}
