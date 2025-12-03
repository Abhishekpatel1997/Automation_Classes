package CollectionsPractice;

public class SumAndAvgOfArray {

	public static void main(String[] args) {
		int[] a= {28,37,35,18,21,23,24,25};
		int age=0;
		for(int i=0;i<a.length;i++) {
			
			age=age+a[i];
		}
		int sum=age;
		int avg=sum/a.length;
		System.out.println("Sum of total age: "+sum);
		System.out.println("Avg age: "+ avg);

	}

}
