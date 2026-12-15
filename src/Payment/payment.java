package Payment;
interface Refundable{
    double refund();
}
abstract class payment {
    private int paymentID;
    private double amount;
    public payment(int paymentID, double amount) {
        if(amount<=0){
            throw new IllegalArgumentException("The amount you entered is invalid");

        }
        this.paymentID = paymentID;
        this.amount = amount;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    abstract double calculateFee();


    //concerate methods are methods which have both parameter and signature
   public String receipt(){
       double fee = calculateFee();
       double total = getAmount()+fee;
        return "PaymentID:"+getPaymentID()+"\namount: "+getAmount()+"\nFee is" +fee+"\nthe total amount is: "+total;
    }

    public String toString(){
        return getClass().getSimpleName()+"ID: "+getPaymentID()+"Amount: "+getAmount();
    }

}

class CreditPayment extends payment implements Refundable{
    public CreditPayment(int paymentID, double amount) {
        super(paymentID, amount);
    }
    @Override
    public double calculateFee(){
        return getAmount()*0.02;
    }
    @Override
    public double refund(){
        return getAmount();
    }




}

class UpiPayment extends payment implements  Refundable{
    public UpiPayment(int paymentID, double amount) {
        super(paymentID, amount);
    }
    @Override
    public double calculateFee(){
        return 0;
    }
    @Override
    public double refund(){
        return getAmount();
    }
}

class  WalletPayment extends payment{

    public WalletPayment(int paymentID, double amount) {
        super(paymentID, amount);
    }
    @Override
    public double calculateFee(){
        return 5;
    }

}

