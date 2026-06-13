package com.pragati;
import java.util.Scanner;

public class condition {

    public static void main(str[] args){
//
//        boolean isSun = false;
//
//        if(isSun == true)
//            System.out.println("day");
//
//        else
//            System.out.println("night");


        Scanner sc = new Scanner(System.in);
//        int age = sc.nextInt();
//        if(age>=18){
//            System.out.println("you can vote");}
//        else
//                System.out.println("can't vote");



        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();


        if(a>b && a>c){
            System.out.println("a is greater");

        }
        else if (b>a && b>c){
            System.out.println("b is greatest");
        }
        else
            System.out.println("c is greatest");
        }
    }

