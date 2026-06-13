package com.pragati;


// idea = pick the smallest (from unsorted ), put it at the beginning

public class selectionshot {

    public static  void selection(int arr[]){

        for(int i = 0 ; i<arr.length-1;i++){

            int minp= i;

            for(int j = i+1;j<arr.length;j++ ){
                if(arr[minp]> arr[j]){
                    minp = j;
                }

            }

             //swap

            int temp = arr[minp];
            arr[minp] = arr[i];
            arr[i] = temp;
        }

    }

    public static void printarr( int arr[]){
        for(int i =0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }


    public static void main(str[] args){
      int arr[] = {2,4,1,0,8,7} ;

      selection(arr);

      printarr(arr);
    }
}
