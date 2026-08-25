/*
Question:
Create a Java class BankAccount using Encapsulation.

Requirements:
1. Create private variables accountNumber (int) and balance (double).
2. Create a constructor to initialize accountNumber and balance.
3. Create getter and setter methods for accountNumber.
4. Create a getter and setter for balance.
5. The setter for balance should allow only values >= 0.
6. If a negative balance is given, print "Invalid balance".
7. In main(), create a BankAccount object, set the account number
   to 101 and balance to 5000, then display both values.

Expected Output:
Account Number: 101
Balance: 5000.0
*/






import java.util.*;

class BankAccount{
  private int accountNumber;
  private double balance;

   public int getacc(){
    return accountNumber;
   }
    public void setacc(int accountNumber){
      this.accountNumber=accountNumber;
    }

    public double getbaln(){
   return balance;
    }
     public void setbaln(double balance){
      if(balance>=0){
        this.balance=balance;
      }
      else{
        System.out.println("Invalid Balance");
      }
     }


}

public class Main {
    public static void main(String[] args) {
     BankAccount ob=new BankAccount();
     ob.setacc(101);
     ob.setbaln(5000);

     System.out.println("account number:"+ ob.getacc());
     System.out.println("Balance:"+ ob.getbaln());


    }
}
