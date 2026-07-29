package array;

public class Main {


    //use for loop
    public static int getSumForLoop(int[] arr){
      int sum = 0;
       for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }
    System.out.println(sum);
    return sum;
    }

    //use while loop
    public static int getSumWhileLoop(int[] arr){
     int sum_2 = 0;
    int i = 0;

    while (i < arr.length) { // condition
        sum_2 += arr[i];
        i++;  
    }
    System.out.println(sum_2);
    return sum_2;
    }

    //use recursion
    public static int getSumUseRecurtion(int[] arr,int index){
    
    getSumUseRecurtion(arr,index+1);
    return 1;
    }
    public static void main(String[] args) {
        
    int[] arr = {1,23,45,54,56,21};
    
     int number = getSumForLoop(arr);
     int number_2 = getSumWhileLoop(arr);

     System.out.println("number  for    "+number);
     System.out.println("number while    "+number_2);
    
// recurshion

    

    }
    
}
