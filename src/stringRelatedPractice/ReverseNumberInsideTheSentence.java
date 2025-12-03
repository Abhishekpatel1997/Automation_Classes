package stringRelatedPractice;

public class ReverseNumberInsideTheSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "ab12cd45ef9";
	    for(int i=0;i<s.length();i++) {
	    	if(s.charAt(i)>='a' && s.charAt(i)<='z') {
	    		System.out.print(s.charAt(i));
	    	}else {
	    		if(s.charAt(i+1)>='0') {
	    			System.out.println(s.charAt(i+1)+""+s.charAt(i));
	    		}else {
	    			continue;
	    		}
	    	}
	    	
	    	
	    }
	}

}
