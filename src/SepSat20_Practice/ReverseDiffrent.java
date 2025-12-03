package SepSat20_Practice;

public class ReverseDiffrent {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub

		String s= "This is java";
		String[] arr=s.split(" ");
		for(int i=0;i<arr.length;i++) 
		{
			String[] arr2=arr[i].split("");
		for(int j=arr2.length-1;j>=0;j--) 
		{
			System.out.print(arr2[j]);
		}
		System.out.print(" ");
		}
		
	}
}
	


