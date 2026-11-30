package Constructors;

public class ParameterizedConstructor {
   String name;
   int rollNumber;
   int age;
   //constructor creation
   ParameterizedConstructor(String studentname,int studentroll, int studentage){
       this.name=studentname;
       this.rollNumber=studentroll;
       this.age=studentage;
   }
   //method
    void dsiplaydetails(){
       System.out.println("Name: "+ name);
        System.out.println("rollnum: "+ rollNumber);
        System.out.println("Age: "+ age);

    }
    public static void main(String[] args){
       // object creation
       ParameterizedConstructor p= new ParameterizedConstructor("Mouni",101,20);
       ParameterizedConstructor p1=new ParameterizedConstructor("Bhavana", 102,20);
      // object calling
       p.dsiplaydetails();
       System.out.println("........................");
       p1.dsiplaydetails();
    }

}
