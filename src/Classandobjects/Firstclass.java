package Classandobjects;

public class Firstclass {
      //class creation
      //instance variables
       String name;
       int rollnumber;
       int age;
       //instance method
       void study(){
           System.out.println(name + " is studying");
       }
       void displayDetails(){
           System.out.println("Name:" + name);
           System.out.println("RollNumber: "+ rollnumber);
           System.out.println("Age: "+ age);
       }
       public static void main(String[] args){
           //creating object
           Firstclass data = new Firstclass();
           data.name="Mouni";
           data.rollnumber=101;
           data.age=20;
           data.study();
           data.displayDetails();//calling the object method
       }



 }
