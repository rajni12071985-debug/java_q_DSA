package com.pragati;

public class practice_2 {

    public static int num_count(int arr[][] ,int key){
        int count = 0;

        for(int i = 0 ; i<arr.length; i++){

            for(int j = 0 ; j<arr[0].length ; j ++){

                if(arr[i][j]==key){
                    count++;
                }

            }

        }
        return count;
    }

    public static int sum_arr(int array[][], int row_no){
        int sum = 0;
        for(int i = 0; i<array[0].length; i++){

                sum += array[row_no-1][i];


        }
        return sum;
    }

    public static void transpose_matrix(int A[][] ,int row , int col){

        for(int i = 0 ; i<col;i++){
            for(int j = 0 ; j<row ; j++){
                System.out.print(A[j][i] +" ");
            }
            System.out.println();
        }



    }

    public static void main(str[] args){
        int arr[][]= {{4,7,8},{8,8,7}};
        int key = 7;
        System.out.println( num_count(arr,key));

        int array[][] = {{1,4,9},{11,4,3},{2,2,3}};
        int row_no = 2;
        System.out.println(sum_arr(array,row_no));

        int A[][]= {{1,2,3},{4,5,6},{7,8,9}};
        int row = A.length;
        int col = A[0].length;
        transpose_matrix(A,row,col);
    }
}
