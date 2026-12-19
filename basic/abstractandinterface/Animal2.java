package basic.abstractandinterface;

public class Animal2 extends Movie{
    public int heroFee=25000000;
    public void setMovieName(String name){
        name="Animal";
    }


    public static void main(String[] args) {
        Animal2 ranbir=new Animal2();
        ranbir.setMovieName("Animaal 2");
        System.out.println(ranbir.getMovieName());
        System.out.println(ranbir.heroFee);

    }
}
