interface Transactionable{
    public void deposit(double amount);
    public void withdraw(double amount);
}
interface ServiceChargeable{
    public void deductCharge();
}

abstract class Account implements Transactionable,ServiceChargeable{
    private String accNo;
    private double balance;

    public Account(String accNo, double balance){
        this.accNo=accNo;
        this.balance=balance;

    }
@Override
    public void deposit(double amount){
        balance=balance+amount;

    }
@Override
    public void withdraw(double amount){
        balance=balance-amount;
    }
    public abstract void displayAccountType();

    @Override
    public void deductCharge(){
        System.out.println("Charge deducted");
    }
}
    Class CurrentAccount extends Account{
        private double svgCharge;
         public CurrentAccount(String accNo,double balance, double svgCharge){
            super(accNo,balance);
            this.svgCharge=svgCharge;

         }
         @Override
         public void displayAccountType(){
            System.out.println("AccountType is CurrentAccount");
         }
    }

Class SalaryAccount extends Account{
        private String employerName;
         public SalaryAccount(String accNo,double balance, String employerName){
            super(accNo,balance);
            this.employerName=employerName;

         }
         @Override
         public void displayAccountType(){
            System.out.println("AccountType is SalaryAccount");
         }
    }

  

      







