package com.pragati;

public class bubbleshot {

    public static void bubbleshot(int arr[]){
        int n = arr.length;
        for(int i = 1;i<n;i++){

            for(int j = 0; j<n-i;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }



            }
        }

    }

    public static void printarr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(str[] args){


        int arr[] = {2,5,1,7,4,3,0};

        bubbleshot(arr);

        printarr(arr);

    }
}
