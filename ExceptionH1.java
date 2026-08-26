import java.util.InputMismatchException;
import java.util.Scanner;
class DivideByZeroException extends Exception{

  public DivideByZeroException(String m){
     super(m);
  }
}

public class Main{
  public static void main (String[] args) {
    int a=0;
    int b=0;

    Scanner sc= new Scanner(System.in);

    try{
     a= sc.nextInt();
     b=sc.nextInt();
     System.out.println("Input is correct");

   try{

    if(b==0){
      throw new DivideByZeroException("Division by zero is not allowed");

    }
    else{
     System.out.println(a/b);
   }
   }
    

   catch(DivideByZeroException e){
    System.out.println(e.getMessage());
   }
  
  }
  catch(InputMismatchException e){
      System.out.println("Invalid input! Please enter integers only");
    }

}
}
