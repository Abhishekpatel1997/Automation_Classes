package java_package2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Result {

	public static List<Integer> getEvenNumbers(List<Integer> numbers) {
        // Write your code here
		List<Integer> evenList=new ArrayList<>();
		
		for(int num : numbers) {
			if(num%2==0) {
				evenList.add(num);
			}
		}
		return evenList;
    }
}


   
