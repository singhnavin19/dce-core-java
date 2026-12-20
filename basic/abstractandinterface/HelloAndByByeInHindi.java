package basic.abstractandinterface;

import basic.encap.ProductPrice;

public class HelloAndByByeInHindi implements InerfaceExample,Test{

    @Override
    public void hello() {
        System.out.println("Namaste");
    }

    @Override
    public void byeBye() {
        System.out.println("अलविदा");
    }

    static void main() {
        HelloAndByByeInHindi helloAndByByeInHindi=new HelloAndByByeInHindi();
        helloAndByByeInHindi.hello();
        helloAndByByeInHindi.message();
        helloAndByByeInHindi.byeBye();
        System.out.println(helloAndByByeInHindi.income);
        ProductPrice h=new ProductPrice();
        h.setPrice(200);
        System.out.println(h.getPrice());
    }

    @Override
    public void message() {
        System.out.println("khana khakar Jana");
    }
}
