package SingletonDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class Dbconnectionpool {
    private String url;
    private int maxpoolsize;
    private String password;
    private List<String> connections;
    private static Dbconnectionpool instance;



    private Dbconnectionpool(String url, int maxpoolsize, String password) {

        this.url = url;
        this.maxpoolsize = maxpoolsize;
        this.password = password;
        this.connections = new ArrayList<>((maxpoolsize));
    }

    public static Dbconnectionpool getInstance(String url,int maxpoolsize,String password){
        //double lock checking method;
        if(instance==null) {
            synchronized (Dbconnectionpool.class) {
                if (instance == null) {
                    instance = new Dbconnectionpool(url, maxpoolsize, password);
                }
            }
        }
        return instance;
    }


//  static{
//       instance = new Dbconnecctionpool("xyz",10,"moun");
//  }
//    public static Dbconnecctionpool getInstance(){
//       return instance;
//    }



}
