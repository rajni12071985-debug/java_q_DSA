package com.pragati;
import java.util.Scanner;


public class function {
//    public static void printMyName(String name){
//        System.out.println(name);
//
//        return ;
//    }
//
//    public static int SumTwoNum( int a , int b){
//      int   sum = a+b;
//      return sum ;
//
//    }


    public static int productOfTwoNum(int a , int b) {

        int product = a*b;

        return product;

    }
    public static void main( str[] args){


        Scanner sc = new Scanner(System.in);
//        String name= sc.next();
//
//        printMyName(name);


//        int a = sc.nextInt();
//        int b = sc.nextInt();
//       System.out.println( SumTwoNum( a,b));


        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(productOfTwoNum (a,b));










    }
}
