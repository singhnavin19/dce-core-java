package nityam;

import java.util.Scanner;

public class IfExample {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter nityam %");
        int nityamPercentage=sc.nextInt();
        System.out.println("Enter meghna %");
        int meghaPercentage=sc.nextInt();

        if(nityamPercentage>meghaPercentage){ //true
            System.out.println("nityam's iphone");
        }else{//false at line 13
            System.out.println("meghna's iphone");
        }


        System.out.println("enter Rohit %");
        int rohit=sc.nextInt();

        if(nityamPercentage>meghaPercentage && nityamPercentage>rohit){
            System.out.println("Nityam will get new iphone");
        }
        if(meghaPercentage>nityamPercentage && meghaPercentage>rohit){
            System.out.println("Meghna will be new iphone");
        }
        if (rohit>meghaPercentage&& rohit>nityamPercentage){
            System.out.println("Rohit will get new iphone");
        }

    }
}
