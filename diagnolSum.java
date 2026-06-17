
//   diagonal sum  i== j so we say that arr[i][i]
//     for second diagonal   i + j = n-1    so we say that arr[i][n-1-i]
//   agr asse use krege toh second loop nhi chlana padega ....





package com.pragati;

public class diagnolSum {


    public static int diagonalsum(int arr[][]){

        int sum = 0;

        for(int i = 0; i<arr.length; i++){

            sum = sum + arr[i][i];

            if( i!= arr.length-i-1){
                sum += arr[i][arr.length-i-1];
            }
        }

        return sum;
    }

    public static void main(str[] args){

        int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};

        System.out.println(diagonalsum(arr));
    }
}
