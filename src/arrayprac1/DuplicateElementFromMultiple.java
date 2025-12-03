package arrayprac1;

public class DuplicateElementFromMultiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			int arr[]={10,12,87,10,10,12,12,100,78, 78, 12, 56, 89, 100, 45,102,87,56};

		    System.out.print("{");
			for(int i=0;i<arr.length;i++)
			{
			    int num=0;
			    for(int k=0;k<i;k++){
			        if(arr[i]==arr[k]){
			            num++;
			        }
			    }
			   
			    if(num==0)
			    {
			        for(int j=i+1;j<arr.length;j++)
			        {
			            if(arr[i]==arr[j]){
			                System.out.print(arr[i]+",");
			                break;
			            }
			        }
			    }
			    
			    
			    
			   
			}
			
			
		     System.out.print("}");
			
		

	}

}
