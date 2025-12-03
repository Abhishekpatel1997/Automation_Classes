package SepSat20_Practice;

public class DuplicateElementArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {22,65,22,78,89,22,78,65,22,65,89,89};
		for(int i=0;i<arr.length;i++) 
		{
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println("This is an duplicate number:"+ arr[i]);
					break;
				}
			}
		}

	}

}
