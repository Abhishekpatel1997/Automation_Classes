package SepSat20_Practice;

public class ArrayAddOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {3,7,6,9,2};
		//output want: 3,4,7,8,10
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
		
		for(int data:arr) {
			System.out.print((data*2)+" ");
			
		}
	}

}
