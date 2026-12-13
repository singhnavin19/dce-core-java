package nityam;

import java.util.Scanner;

public class NestedIf {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter nityam's percentage");
        int nityamPercentage=sc.nextInt();
        if(nityamPercentage>90){
            System.out.println("Iphone assured");
            System.out.println("please enter IT percentage");
            int itPercent=sc.nextInt();
            if(itPercent>95){
                System.out.println("Laptop assured");
            }
        }

    }
}
