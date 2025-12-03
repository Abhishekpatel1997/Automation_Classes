package SepSat20_Practice;

public class SumOfRemaining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {3,7,6,9,2};
		//output want: 3,4,7,8,10
		int arr2[]=new int[arr.length];
		
		int sum=0;
		for(int data:arr) {
			sum=sum+data;
		}
		
		
		for(int i=0;i<arr.length;i++) {
			arr2[i]=sum-arr[i];
		}
		
		System.out.print("After sum of remaining:");
		for(int res:arr2) {
			System.out.print(res+",");
		}
	}

}
