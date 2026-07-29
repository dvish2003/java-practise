package oop.encapsulate;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
      
    //with out encapsulate
    //   encap encap = new encap("vishan" , 23);
    //   System.out.println(encap.name);
    //   System.out.println(encap.age);


    //with encap
    encap encap = new encap();
    encap.setAge(12);
    encap.setName("pakaya");

    System.out.println("age.   "+encap.getAge());
    System.out.println("name   "+encap.getName());
  




    }
}