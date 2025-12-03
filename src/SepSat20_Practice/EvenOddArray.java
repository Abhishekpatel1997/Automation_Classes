package SepSat20_Practice;

public class EvenOddArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= { 3,4,11,5,6,7,8,9,-8,-3};
		int evencount=0;
		int oddcount=0;
		int negativeno=0;
		for(int i=0;i<arr.length;i++) {
			int num=arr[i];
			if(num<0) {
				negativeno++;
			} else if(num>=0){
				if(num%2==0) {
					
					evencount++;
				}else {
					oddcount++;
				}
			}
			
		}
		System.out.println("Even count is:"+evencount);
		System.out.println("Odd count is :"+ oddcount);
		System.out.println("Negative number is:"+ negativeno);

	}

}
