package SepSat20_Practice;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {40, 67,30,22,32};
		for(int i=0;i<arr.length;i++) 
		{
			for(int k=i+1;k<arr.length;k++) 
			{
				if(arr[i]>arr[k])
				{
					int temp=arr[i];
					arr[i]=arr[k];
					arr[k]=temp;
				}
			}
		}
		
		System.out.println("Second largest array is:"+arr[arr.length-2]);
		
		

	}

}
