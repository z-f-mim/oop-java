import java.util.*;
class Human{
  String name;
  int age;
  public Human(String name, int age ){
  this.name=name;
  this.age=age;


  }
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


  }



public class Main {
    public static void main(String[] args) {

      Student ob= new Student("raheel",5,47,1);
         ob.display();
      
      
    }
}
