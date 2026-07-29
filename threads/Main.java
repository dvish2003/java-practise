package threads;


class MyThread extends Thread{
    @Override
    public void run(){
       int[] arr = {21,23,21,234,34,43};
       int sum = 0;

       for (int i = 0; i < arr.length; i++) {
           sum += arr[i];
       }
       System.out.println("...........  "+sum);
    }
}


class MyThread_2 implements Runnable{

    @Override
    public void run() {
       System.out.println("my runnbale");
    }
    
}
public class Main {
    
    public static void main(String[] args) {
        //1 extend thread
        MyThread thread = new MyThread();
        thread.start();

        //runnble thread
        MyThread_2 myThread_2 = new MyThread_2();
        Thread thread2 = new Thread(myThread_2);
        thread2.start();
    }
}
