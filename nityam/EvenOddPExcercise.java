package nityam;

import java.util.Scanner;

public class EvenOddPExcercise {
    static void main(String[] args) {
        int no;
        Scanner sc=new Scanner(System.in);
        System.out.println("please enter value of no");
        no=sc.nextInt();

        if(no%2==0){
            System.out.println("Even number");
        }
        if(no%2!=0) {
            System.out.println("Odd Number");
        }
    }
}
