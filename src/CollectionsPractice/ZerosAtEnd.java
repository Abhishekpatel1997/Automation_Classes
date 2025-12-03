package CollectionsPractice;

public class ZerosAtEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i[] = {4, 6, 0, 8, 0, 9, 0, 1};
		int index=i.length-1;
		int a=0;
		for(int j=0;j<i.length;j++){
		    if(i[j]!=0)
		    {
		        i[a]=i[j];
		        a++;
		    }
		}
		
		while(a<=index){
		    i[a]=0;
		    a++;
		}
		
		System.out.print("{");
		for(int x:i){
		    System.out.print(x+" ");
		}
		System.out.print("}");

	}

}
