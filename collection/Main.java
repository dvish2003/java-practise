package collection;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
List<Integer> arr = Arrays.asList(1, 2, 3, 456, 44, 44, 44, 44, 21, 34, 45, 55);  //list
System.out.println("list "+arr);


HashSet<Integer> arr_1 = new HashSet<>(
    Arrays.asList(1, 2, 3, 456, 44, 44, 44, 44, 21, 34, 45, 55)
);System.out.println("list set "+arr_1);


HashSet<Integer> arr_3 = new HashSet<>(arr);
System.out.println(arr_3);


    }
}

