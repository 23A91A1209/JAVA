package Ploymorphism;
class shape{
    public void calculateArea(){
        System.out.println("calculating area for different shapes");
    }
}
class circle extends shape{
    private double r;
    public circle(int r) {
        this.r = r;
    }

    @Override
    public void calculateArea(){
        double area = Math.PI*r*r;
        System.out.println("Area of circle: "+area);
    }

}
class rectangle extends shape{
    private int l,w;
    public rectangle(int l,int w) {
        this.l=l;
        this.w = w;
    }

    @Override
    public void calculateArea(){
         int area=l*w;
        System.out.println("Area of Rectangle: "+area);
    }
}
class square extends shape{
    private int s;
    public square(int s){
        this.s=s;
    }
    @Override
    public void calculateArea(){
        int area=s*s;
        System.out.println("Area of square: "+area);
    }
}
public class RuntimePolymorphism {

    public static void main(String[] args){
         shape s= new shape();
         s=new circle(5);
         s.calculateArea();

         s=new rectangle(2,3);
         s.calculateArea();

         s=new square(4);
         s.calculateArea();
    }
}
