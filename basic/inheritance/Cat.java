package basic.inheritance;

public class Cat extends Animal{
    public void sound(){
        System.out.println("meow meow");
    }

    static void main(String[] args) {
        Cat c=new Cat();
        c.sound();
        c.animalName("CAT");
        c.numberOfAnimal=101;
        c.animalName("CAT");


    }
}
