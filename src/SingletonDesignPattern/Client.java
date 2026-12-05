package SingletonDesignPattern;

public class Client {
    public static void main(String[] args){
        Dbconnectionpool pool1= Dbconnectionpool.getInstance("xyz",10,"abc");
        Dbconnectionpool poll2= Dbconnectionpool.getInstance("abc",11,"alice");
        System.out.println("DEBUG");
    }
}

