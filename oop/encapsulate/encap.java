package oop.encapsulate;


//with out ancapsulate

// public class encap {
//     public String name;
//     public int age;
    
//    //no arg constrcutor
//     public encap (){}

//      //all arg constrcutor
//     public encap (String name_1 , int age_1){
//         this.age = age_1;
//         this.name = name_1;

//     }
// }



//with encapsulate


/**
 * encap
 */
public class encap {
    private String name;
    private int age;

    public encap (){}


    public int getAge(){
        return this.age;
    }

    public void setAge(int age_1){
        this.age = age_1;
    }

        public String getName(){
        return this.name;
    }

    public void setName(String name_1){
        this.name = name_1;
    }
}