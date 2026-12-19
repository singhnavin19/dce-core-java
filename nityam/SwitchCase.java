package nityam;

import java.util.Scanner;

public class SwitchCase {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("please enter number between 1-10");
        int no=scanner.nextInt();
        switch (no){

            case 1: //case (no==1)
                System.out.println("Case One");
                break;
            case 2:
                System.out.println("Case two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;

        }

//        if(no==1){
//            System.out.println("One");
//        }else if(no==2){
//            System.out.println("Two");
//        }else if(no==3){
//            System.out.println("Three");
//        }else if(no==4){
//            System.out.println("Four");
//        }else if(no==5){
//            System.out.println("Five");
//        }else if(no==6){
//            System.out.println("Six");
//        }else if(no==7){
//            System.out.println("Seven");
//        }else if(no==8){
//            System.out.println("Eight");
//        }else if(no==9){
//            System.out.println("Nine");
//        }else if(no==10){
//            System.out.println("Ten");
//        }else{
//            System.out.println("expected number is between 1-10 but entered is ="+no);
//        }


    }
}
