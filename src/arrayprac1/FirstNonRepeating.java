package arrayprac1;

public class FirstNonRepeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String Sentance="amazaazzon";
	    String[] arr=Sentance.split("");
	    String blank="";
	    String nonrep="";
	    for(int i=0;i<arr.length;i++)
	    {
	       int num=1; 
	       if(!blank.contains(arr[i]) && !arr[i].contains(" "))
	       {
	           
	           for(int j=i+1;j<arr.length;j++)
	           {
	               
	                   if(arr[i].equals(arr[j]))
	               {
	                   num++;
	               }
	               
	               if(arr[i].equals(arr[j]) && !blank.contains(arr[i])){
	                   blank=blank+arr[i];
	               }
	               
	               
	           }
	           System.out.println("Frequency of "+arr[i] +":"+ num);
	           
	           if(num==1){
	               nonrep=nonrep+arr[i];
	           }
	           
	       }else
	       {
	           
	           continue;
	       }
	               
	     
	    }
	    System.out.println("All Duplicate character: "+ blank);
	    //System.out.println("First repeating charcter: "+ blank.charAt(1));
	    //System.out.println("Non rep:"+ nonrep.charAt(0));
	    
	}

}
