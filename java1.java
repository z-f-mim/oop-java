import java.util.*;

 class Student {
         String name;
         int id;
         double cgpa;
} 
   public class Main{
    public static void main(String[] args) {
      Student st= new Student();
          st.name="Mim";
          st.id=411;
          st.cgpa=3.88;
          System.out.println(st.name+st.id+st.cgpa);
    }
}
