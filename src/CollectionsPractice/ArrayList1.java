package CollectionsPractice;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Integer> list=new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(25);
		list.add(30);
		list.add(35);
		list.add(10);
		list.add(20);
		list.add(25);
		list.add(30);
		list.add(35);
		System.out.println("Original list of numbers:"+ list);
		
		HashSet<Integer> uniqueNumbers=new HashSet<>(list);
		System.out.println("un"+ uniqueNumbers);
		ArrayList<Integer> removeDuplicate=new ArrayList<>(uniqueNumbers);
		System.out.println("After removing duplicate numbers:"+ removeDuplicate);
		

	}

}
