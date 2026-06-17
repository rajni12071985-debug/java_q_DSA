package com.pragati;
import java.util.Scanner;
public class Search_2d_array {

    public static void staircase_search(int arr[][] ,  int key){

        int row = 0, col = arr[0].length -1;

        while( row <arr.length && col >=0){

            if (arr[row][col] == key){
                System.out.println("key found at : "+ row +","+col) ;

               break;
            }

            else if (key < arr[row][col]){
                 col--;

            }
            else
                row++;
        }
    }

    public static void main(str[] args ){
        int arr[][] = { {1,2,3},
                        {4,5,6},
                        {7,8,9}
                               };
      Scanner sc = new Scanner(System.in) ;

        System.out.print("Enter your key here : ");
        int key = sc.nextInt();

        staircase_search(arr,key);

    }
}
