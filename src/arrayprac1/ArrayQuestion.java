package arrayprac1;

import java.util.HashSet;

public class ArrayQuestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {2,3,4,3,3,7,6,6,6,8,6,9,9};
		for(int i=0;i<a.length;i++) {
			int num=1;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j]) {
					num++;
				}else {
					break;
				}
				
				
			}
			if(num>1) {
				System.out.println(a[i]+":"+ num);
				Set<int> arr=new HashSet<>();
			}
			
		}
	}

}
