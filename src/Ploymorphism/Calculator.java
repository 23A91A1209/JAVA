package Ploymorphism;


public class Calculator {

    public int add(int a,int b){
        int sum=a+b;
        System.out.println("additon of two number "+sum);
        return sum;
    }
    public int add(int a,int b,int c){
        int sum=a+b+c;
        System.out.println("Additon of three numbers "+sum);
        return sum;
    }
    public double add(double a, double b){
        double sum= a+b;
        System.out.println("Additon of float numbers "+sum);
        return sum;
    }
    public static void main(String[] args){
        Calculator c= new Calculator();
        c.add(3,4);
        c.add(3,4,5);
        c.add(1.2,2.3);
    }
}
