package com.pragati;
import java.util.Scanner;
import java.util.Arrays;

public class BinarySearch {


    public static void main(str[] args){

         Scanner sc= new Scanner(System.in);
//        int array[] = {4,6,1,3,8,2};
//         int str = 0;
//         int end = array.length-1;
//        System.out.print("Enter key : ");
//
//         int key = sc.nextInt();
//
//         Arrays.sort(array);
//
//         int mid = (str+end)/2;
//
//         if( key >mid){
//
//             for (int i = mid ; i<end;i++){
//
//                 if(key == array[i]){
//                     System.out.println("your no present at index " + i);
//                 }
//             }
//         }
//
//
//         if(key<mid){
//
//             for(int i = 0 ; i<mid;i++){
//                 if(array[i] == key){
//
//                     System.out.println("your no present at index"+ i);
//                 }
//             }
//         }
//
//
//         if (key ==array[mid ]){
//
//             System.out.println("your no present at " + mid);
//         }



       int array[] = {2,4,6,1,9,0};

     int start = 0;
      int end = array.length-1;
      int key = sc.nextInt();

      Arrays.sort(array);

      while(start<=end){

          int mid = (start+end)/2;


          if (array[mid] == key){
              System.out.println("found at index " + mid);
          }

          if(key>array[mid]){
              start = mid+1;
          }
          else
              end = mid-1;



          }
      }



    }



