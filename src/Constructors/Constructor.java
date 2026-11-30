package Constructors;

public class Constructor {
    String name;
    int rollNumber;

    //constructor
    Constructor(){
        name="unknown";
        rollNumber=0;
    }
    //void method
    void displayDetails(){
        System.out.println("Name:"+name);
        System.out.println("RollNumber:"+rollNumber);

    }
    public static void main(String[] args){
        //object creation
        Constructor c=new Constructor();
        c.displayDetails();//object calling
    }


}
