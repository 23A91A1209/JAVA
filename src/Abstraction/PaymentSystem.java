package Abstraction;


abstract class Payment{
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void makepayment();
    public void paymentsuccess(){
        System.out.println("Payment success");
    }
}

class upipayment extends  Payment{
    private String upiid;

    public upipayment(double amount, String upiid) {
        super(amount);
        this.upiid = upiid;
    }
    @Override
    public void makepayment(){
        System.out.println("Processing upi payment of $" + amount + "via upi id: "+upiid);

    }
}
class cardpayment extends Payment{
    private String carno;

    public cardpayment(double amount, String carno) {
        super(amount);
        this.carno = carno;
    }
    @Override
    public void makepayment(){
        System.out.println("processing upi payment of $"+amount+"via card"+carno);
    }
}
class cashpayment extends Payment{
    private String cash;

    public cashpayment(double amount, String cash) {
        super(amount);
        this.cash = cash;
    }

    @Override
    public void makepayment(){
        System.out.println("processing upi payment $"+amount +"via cash"+cash);

    }
}
public class PaymentSystem {
     public static void main(String[] args) {
         Payment p;
         p = new upipayment(500, "aliceupi");
         p.makepayment();
         p.paymentsuccess();

         p = new cardpayment(1200, "****-***-***-4321");
         p.makepayment();
         p.paymentsuccess();

         p = new cashpayment(300, "Counter");
         p.makepayment();
         p.paymentsuccess();
     }
}
