package CollectionsPractice;

public class Array {

	public static void main(String[] args) {
		int[] arr= {55,98,777,8654,9845,5637};
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			int a=arr[i];
			for(int j=i+1;j<arr.length;j++)
			{
				int b=arr[j];
				if(a<b)
				{
					//System.out.println(a +" is not a greatest number in a array");
					break;
				}else 
				{
					count++;
					continue;
				}
			}
			int cal=arr.length-i-1;
			if(cal==count) 
			{
				System.out.println("This is a greatest number in the list:"+ a);
			}
		}
		
		 int[] array = {55, 98, 777, 8654, 9845, 5637};
	        int max = array[0];  // Assume first element is largest initially

	        for (int i = 1; i < arr.length; i++) {
	            if (array[i] > max) {
	                max = array[i];
	            }
	        }

	        System.out.println("Largest element in the array is: " + max);

	}

}
