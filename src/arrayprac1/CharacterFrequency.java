package arrayprac1;

public class CharacterFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String Sentance="amaaazzzon";
	    String[] arr=Sentance.split("");
	    String blank="";
	    String duplicate="";
	    String unique="";
	    for(int i=0;i<arr.length;i++)
	    {
	    	int num=1;
	    	for(int j=i+1;j<arr.length;j++) 
	    	{
	    		if(arr[i].equals(arr[j]))
	    		 {
	    			num++;
	    		}
	    	}
	    	
	    	
	    	
	    	
	    	if(!blank.contains(arr[i])) {
	    		System.out.println(arr[i]+"="+ num);
	    		blank=blank+arr[i];
	    		if(num==1) {
		    		unique=unique+arr[i];
		    	}
	    	}
	    	
	    
	    	
	    	
	    }
	    
	    System.out.println("Unique character are:"+ unique);
	}

}
