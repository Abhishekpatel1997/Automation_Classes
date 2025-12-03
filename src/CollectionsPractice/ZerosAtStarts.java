package CollectionsPractice;

public class ZerosAtStarts{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i[] = {4, 6, 0, 8, 0, 9, 0, 1};
		int index=i.length-1;
		for(int j=i.length-1;j>=0;j--){
		    if(i[j]!=0)
		    {
		        i[index]=i[j];
		        index--;
		    }
		}
		
		while(index>=0){
		    i[index]=0;
		    index--;
		}
		
		System.out.print("{");
		for(int x:i){
		    System.out.print(x+",");
		}
		System.out.print("}");
	}

}
