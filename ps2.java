

/*
Create a Java program for a Vehicle System using an abstract class and
multiple interfaces.

Requirements:

1. Create an abstract class Vehicle with:
   - Abstract method start()
   - Concrete method stop() that prints "Vehicle stopped"

2. Create an interface GPS with:
   - showLocation()

3. Create an interface Music with:
   - playMusic()

4. Create a class Car that:
   - Extends Vehicle
   - Implements both GPS and Music
   - start() → prints "Car started"
   - showLocation() → prints "Car location shown"
   - playMusic() → prints "Car music playing"

5. Create a class Bike that:
   - Extends Vehicle
   - Implements start()
   - start() → prints "Bike started"

6. In main():
   - Create one Car object.
   - Call all available Car methods.
   - Create one Bike object.
   - Call its available methods.

Expected output:

Car started
Vehicle stopped
Car location shown
Car music playing
Bike started
Vehicle stopped
*/



























abstract class Vehicle{
    abstract void start();
    void stop(){
        System.out.println("Vehicle stopped");
    }
}

interface GPS{
   void showLocation();
}
interface Music{
     void playMusic();
}

 class Car extends Vehicle implements GPS,Music{
    @Override
    void start(){
        System.out.println("Car started");
    }

    @Override
     public void showLocation(){
        System.out.println("Car location shown");
    }
     @Override
      public void playMusic(){
     System.out.println("Car music playing");
}
}

class Bike extends Vehicle{

    @Override
 void start(){
    System.out.println("Bike started");
 }
}
 public class main{
    public static void main(String[] args){
        Car ob1= new Car();
        Bike ob2=new Bike();
        
        ob1.start();
        ob1.stop();
        ob1.showLocation();
        ob1.playMusic();
        ob2.start();
        ob2.stop();
    }
 }



