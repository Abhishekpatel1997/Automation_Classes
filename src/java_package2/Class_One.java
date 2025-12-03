package java_package2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java_program_classes1.Class_access_check;

public class Class_One {

	public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // pehle input me total numbers lenge
        List<Integer> arr = new ArrayList<>();

        // Input numbers ko ek list me daalna
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }

        // Function call
        List<Integer> result = Result.getEvenNumbers(arr);

        // Output print
        for(Integer num : result){
            System.out.print(num + " ");
        }
    }

}
