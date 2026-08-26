interface shape{

}

interface Colorable{
    void fillColor();
}



class ColoredShape implements shape,Colorable{

   public void fillColor(){
        System.out.println("Fill the shape with color.");
    }
}

  public class Main{
    public static void main(String [] args){
        ColoredShape ob= new ColoredShape();
        ob.fillColor();
    }
  }
