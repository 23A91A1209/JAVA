package Inheritance;

class Employee{
  protected String name;
  protected double salary;
  public Employee(String name,double salary){
      this.name=name;
      this.salary=salary;
  }
  public void display(){
      System.out.println("name"+name);
      System.out.println("salary"+salary);
  }
}
class Developer extends Employee{
    public Developer(String name,double salary){
         super(name,salary);
    }
    public void writeCode(){
        System.out.println(name+"is writing clean,efficient code.");
    }
}
class Tester extends Employee{
    public Tester(String name,double salary){
        super(name,salary);
    }
    public void performTesting(){
        System.out.println(name+"is running automated test cases");
    }
}
public class Hierarchical {
     public static void main(String[] args){
         Developer dev = new Developer("Alice", 95000);
         Tester tes= new Tester("Bob", 80000);

         dev.display();
         dev.writeCode();

         System.out.println("-------------------------");
         tes.display();;
         tes.performTesting();
     }
}
