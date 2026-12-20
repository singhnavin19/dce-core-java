package basic.polymorphism;

public class MethodOverloading {

    MethodOverloading(){
        System.out.println("default");
    }
    MethodOverloading(int i){
        System.out.println("i="+i);
    }
    public void sayHello(char c){
        System.out.println("Hello");
    }
    public void sayHello(int no){
        System.out.println("Hello= "+no);
    }

}
