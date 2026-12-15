package Payment;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<payment> payments = new ArrayList<>();
        payments.add(new CreditPayment(101,2000));
        payments.add(new UpiPayment(102,1500));
        payments.add(new WalletPayment(103,1000));

        for(payment p:payments){
            System.out.println(p);
            System.out.println(p.receipt());
            //instanceof is a class that checks whether an object belongs to a particular class or implements a particular interface
            if(p instanceof Refundable){
                Refundable r = (Refundable) p;
                System.out.println("Refund Amount: "+r.refund());
            }

        }
    }
}
