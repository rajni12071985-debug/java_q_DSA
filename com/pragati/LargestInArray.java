package com.pragati;

import java.util.Scanner;

public class LargestInArray {


    public static void main(str[] args){


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array : ");
         int length = sc.nextInt();



         int arr[] = new int[length];

        System.out.print("Enter array values");

        for (int i =0; i<length; i++){
            arr[i]= sc.nextInt();
        }

         int max = arr[0];

         for(int i=0; i<length; i++){

             if(max <arr[i]){

             max = arr[i];
             }


         }
        System.out.println("largest value : "+ max);

    }
}
