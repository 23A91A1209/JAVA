package Encapsulation;

public class BankAccount {
    private String accountHolder;
    private double balance;
    public BankAccount(String accountHolder,double balance) {
        this.accountHolder = accountHolder;
        if (balance > 0) {
            this.balance = balance;
        }
    }
    //getter
    public double getbalance() {
        return balance;
    }
    //deposite method
    public void deposit(double amount){
        if(amount>0){
        balance=balance+amount;
        System.out.println("Deposit Successful");
        }
        else{
            System.out.println("Invalid deposit amount");
        }
    }
    //withdraw method
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
            System.out.println("withdrawl successful");
        }
        else{
            System.out.println("Invalid withdrawl");
        }
    }

    public void displayAccount(){
        System.out.println("Amount Holder: "+ accountHolder);
        System.out.println("Balance: "+balance);
    }
    public static void main(String[] args){
        BankAccount b= new BankAccount("mouni",50000);
        b.deposit(2000);

        b.withdraw(1000);

        b.withdraw(10000);

        b.displayAccount();
    }


}
