package CollectionsPractice;

public class addapractice {

	public static void main(String[] args) {
		String s="trararra";
		String[] arr=s.split("");
		String blank="";
		int num=1;
		for(int i=0;i<arr.length;i++) {
			
			
			if(arr[i].contains("a"))
			{
				for(int j=1;j<=num;j++) 
				{
					blank=blank+"@";
				}
				num++;
			}
			else 
			{
				blank=blank+arr[i];
				
			}
			
		}
		
		System.out.println(blank);
		
		

	}

}
