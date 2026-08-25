class ColoredShape{

    void fillColor(){
        System.out.println("Fill the shape with color.");
    }
}

interface shape{

}

interface Colorable{
    void fillColor();
}
  public class Main{
    public static void main(String [] args){
        ColoredShape ob= new ColoredShape();
        ob.fillColor();
    }
  }
