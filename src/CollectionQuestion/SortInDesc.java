package CollectionQuestion;

public class SortInDesc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {5,8,3,5,9,6,7,8,1,2,3,9};
		for(int i=0;i<arr.length;i++) 
		{
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.print("{");
		int count=0;
		for(int x:arr) {
			System.out.print(x);
			count++;
			if(count<arr.length) {
				System.out.print(",");
			}
		}
		System.out.print("}");
	}

}
