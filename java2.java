//method overloading- polymorphism
import java.util.*;

 class Student {
         String name;
         int id;
         double cgpa;

         public Student(String name, int id,double cgpa){

          this.name=name;
          this.id=id;
          this.cgpa=cgpa; 
         }

         public Student(){
          name="unknown";
          id=0;
          cgpa=1;
         }
         public Student(String name){
          this.name=name;
          id=0;
          cgpa=1;
         }

         void display(){
          System.out.println("student name is:"+ name+ " student id is:"+ id+ " student cg is:"+ cgpa);
         }

} 
   public class Main{
    public static void main(String[] args) {
      Student st1= new Student("arhaam");
      Student st2= new Student("mim",333,3.50);
      Student st3= new Student();
      st1.display();
      st2.display();
      st3.display();
          
          //System.out.println(st1.name+st1.id+st1.cgpa);
          //System.out.println(st2.name+st2.id+st2.cgpa);
          //System.out.println(st3.name+st3.id+st3.cgpa);
    }
}
