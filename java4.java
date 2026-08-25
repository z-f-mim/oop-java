//abstract
import java.util.*;
 abstract class Human{
  String name;
  int age;
  public Human(String name, int age ){
  this.name=name;
  this.age=age;


  }
     void eat(){
      System.out.println("Human are eating");
     }

     abstract void sleep(); 

}

class Student extends Human{

  int stid;
  int level;

  public Student(String name,int age,int stid,int level){
     super(name,age);
    this.stid=stid;
    this.level=level;
  }
 void display(){
          System.out.println("student name is:"+ name+ " student age:" +age+ " student id is:"+ stid+ " student level is:"+ level);
         }

         @Override
         void eat(){
      System.out.println("Students are eating");
     }

     @Override
     void sleep(){
      System.out.println("Student is sleeping");
     }




  }



public class Main {
    public static void main(String[] args) {

      Student ob= new Student("raheel",5,47,1);
         ob.display();
         ob.eat();
         ob.sleep();
      
      
    }
}
