class DiuStudent {
 String Name;
 int id;
  static String university;


}

public class Main{
  public static void main(String[] args){
 DiuStudent ob= new DiuStudent();
 DiuStudent ob1= new DiuStudent();
    ob.Name="mim";
    ob.id=411;
    ob.university="Diu";
System.out.println(ob.Name+ob.id+ob.university);

    ob1.Name="Him";
    ob1.id=455;
    ob1.university="Du";
       System.out.println(ob.Name+ob.id+ob.university);
       System.out.println(ob1.Name+ob1.id+ob1.university);
  }

}
