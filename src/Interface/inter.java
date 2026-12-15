package Interface;
interface  Vehicle{
    void start();
    void stop();
}
class car implements Vehicle{
    @Override
    public void start(){
        System.out.println("car is started");
    }

    @Override
    public void stop(){
        System.out.println("card is stopped");
    }
}
class Bike implements Vehicle{
    @Override
    public void start() {
        System.out.println("Bike is started");
    }

    @Override
    public void stop() {
        System.out.println("Bike is stopped");
    }
}
class Bus implements Vehicle{
    @Override
    public void start(){
        System.out.println("bus is startted come fast!");
    }
    @Override
    public void stop(){
        System.out.println("ohhh my gosh, bus got troubled");
    }
}
public class inter {
    public static void main(String[] args) {
        Vehicle v;
        v = new car();
        v.start();
        v.stop();
        System.out.println();

        v= new Bike();
        v.start();
        v.stop();

        System.out.println();

        v= new Bus();
        v.start();
        v.stop();

    }

}
