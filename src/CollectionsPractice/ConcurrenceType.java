package CollectionsPractice;

public class ConcurrenceType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="the automation tester";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++) {
			String[] sh= str[i].split("");
			for(int j=sh.length-1;j>=0;j--) {
				if(sh[j]==sh[0]) {
					System.out.print(sh[j].toUpperCase());
				}else {
					System.out.print(sh[j]);
				}
				
			}
			System.out.print(" ");
		}
	}
}