package arrayprac1;

public class FirstQue {

	public static void sumnum(int sum) {
		
		int arr[]= {4,5,7,11,9,13,8,12};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				int n1=arr[i]+arr[j];
				if(n1==sum) {
					System.out.println("{"+arr[i]+","+arr[j]+"}");
				}
				
				
			}
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		sumnum(18);
		
	}

}
