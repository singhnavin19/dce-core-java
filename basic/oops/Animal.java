package basic.oops;
import basic.loop.*;
import basic.hello.*;

public class Animal {
    int i=10;

    Animal(){
        System.out.println("Aniaml constructor");
    }
    Animal(int i){
        System.out.println("i");
    }
    public void sound(){
        System.out.println("Aniamal sound");
    }

    static void main(String[] args) {
        System.out.println("main method");
        Animal a1=new Animal(10);
        a1.sound();
        ForLoopBasic b=new ForLoopBasic();
        DoWhileLoop d=new DoWhileLoop();


    }


}
