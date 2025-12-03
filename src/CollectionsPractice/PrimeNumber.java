package CollectionsPractice;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {23,7,17,13,11,8,9,3,11};
		for(int i=0;i<arr.length;i++) 
		{
		int num=arr[i];
		int count=0;
		for(int j=2;j<num;j++ ) 
		{
			
			if(num % j == 0) 
			{
				count++;
				break;
			}
		}
		
		if(count==0) {
			System.out.println("This is a prime number: "+ num);
		}else {
			System.out.println("This is not an prime number:"+ num);
		}
		
		}
		
		

	}

}
