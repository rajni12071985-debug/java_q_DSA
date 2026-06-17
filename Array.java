package com.pragati;

import java.util.*;

public class Array {

  public static void main(str[] args){

//
//    int[] marks = new int[3];
//    marks[0] = 89;
//    marks [1]= 45;
//    marks [2] = 98;
   // System.out.println(marks[0]);
  //  System.out.println(marks.length);
  //  System.out.println(marks[2]);


    // sort
   // System.out.println(marks[1]);
//    Arrays.sort(marks);
   // System.out.println(marks[1]);


//    int[] num = {45,78,90};
//
//    int[][] final_num = {{34,56,67,},{56,67,89}};
//
//    System.out.println(final_num[1][2]);


    Scanner sc =new Scanner(System.in);
    System.out.println("enter row ");
    int row = sc.nextInt();
    System.out.println("enter column");
    int col = sc.nextInt();



    int arr[][]= new int[row][col];

    for (int i = 0 ; i<row; i++){

        for ( int j = 0; j<col; j++){


            arr[i][j]=sc.nextInt();
      }
    }
    System.out.println("ENTER X ");
    int x = sc.nextInt();

    for (int i = 0 ; i<row; i++){

        for ( int j = 0; j<col; j++) {
            if (arr[i][j] == x) {
                System.out.println("present");
            }


        }
    }







}}
