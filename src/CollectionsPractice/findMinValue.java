package CollectionsPractice;

public class findMinValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double arr[] = {12, 78, 8000, 148, 56, 8999, 10.89, 788, 12, 9999, 10.25, 'a', 100};
		double min=arr[0];
		for(double num:arr){
		    if(num<min){
		        min=num;
		    }
		}
		System.out.println("Minimum value is :"+ min);
		
		double max=arr[0];
		for(double num:arr){
		    if(num>max){
		        max=num;
		    }
		}
		System.out.println("Maximum value is :"+ max);
	}

}
