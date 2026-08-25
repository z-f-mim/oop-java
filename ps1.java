/*
Create an abstract class Instrument with two abstract methods: play() and adjust().
The class should also have one concrete method: compose().

Then, create three subclasses: Guitar, Keyboard, and Violin.
Each subclass should implement the required methods from the Instrument class.

Finally, in a TesterClass, create an object of each subclass and call every
method on each object.

The output should display the corresponding messages for each method call:

Guitar Class:
In the playing method of Guitar
Adjusting the strings of Guitar
Composing music for Guitar

Keyboard Class:
In the playing method of Keyboard
Adjusting the keys of Keyboard
Composing music for Keyboard

Violin Class:
In the playing method of Violin
Adjusting the strings of Violin
Composing music for Violin
*/






abstract class Instrument{
    abstract void play();
    abstract void adjust();
    void compose(){
        System.out.println("composing something");
    }

} 

class Guitar extends Instrument{
    @Override
    void play(){
    System.out.println("In the playing methos of guitar");
}
@Override
void adjust(){
    System.out.println("Adjusting the strings of guitar");

}

@Override
void compose(){
    System.out.println("Composing music for guitar");

}
}


class Keyboard extends Instrument{
    @Override
    void play(){
    System.out.println("In the playing methos of Keyboard");
}
@Override
void adjust(){
    System.out.println("Adjusting the keys of Keyboard");

}

@Override
void compose(){
    System.out.println("Composing music for Keyboard");

}
}

class Violin extends Instrument{
    @Override
    void play(){
    System.out.println("In the playing methos of Violon");
}
@Override
void adjust(){
    System.out.println("Adjusting the strings of Violin");

}

@Override
void compose(){
    System.out.println("Composing music for Violon");

}
}


public class TesterClass{
    public static void main(String[] args){

        Guitar ob1= new Guitar();
        Keyboard ob2= new Keyboard();
        Violin ob3=new Violin();


        ob1.play();
        ob1.adjust();
        ob1.compose();
        ob2.play();
        ob2.adjust();
        ob2.compose();
        ob3.play();
        ob3.adjust();
        ob3.compose();

    }
}












