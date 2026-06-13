package com.pragati;

public class practice {

    public static void BubbleShot(int arr[]){

        for(int i = 0; i<arr.length-1; i++){
             for (int j = 0; j<arr.length-i-1;j++){
                 if(arr[j]< arr[j+1]){
                     int temp = arr[j];
                     arr[j] = arr[j+1];
                     arr[j+1] = temp;
                 }
             }
        }



    }



    public static void selectionsort(int arr[]){

        for(int i = 0 ; i<arr.length-1; i++){
            int minp = i;
            for(int  j = i+1 ; j< arr.length; j ++ ){
                if(arr[minp] <arr[j]){
                    minp = j;
                }

            }

            int temp = arr[minp];
            arr[minp] = arr[i];
            arr[i] = temp;
        }
    }


    public static void countingsort(int arr[]){

        int max = arr[0];

        for(int i = 0 ; i< arr.length ; i++){
             if (max < arr[i]){
                 max = arr[i];

             }}
        int count []   = new int[ max +1]  ;

             for(int i = 0 ; i<count.length; i++){
                 count[arr[i]]++;
             }

        // sorting
        int j =arr.length-1;
    for(int i = count.length -1; i>0 ; i--){
        while(arr[i]>0){

            arr[ i] = j;
            j--;
            count[i]++;


        }
    }

    }


    public static void printarr(int arr[]){

        for (int i = 0 ; i<arr.length ;i++ ){
            System.out.print(arr[i] + " ");
        }

    }


    public static void main(str[] args){
        int arr[] = {3,6,2,1,8,7,4,5,3,1};

        BubbleShot(arr);
        printarr(arr);
        System.out.println();

        selectionsort(arr);


        printarr(arr);

        System.out.println();

        countingsort(arr);
        printarr(arr);
    }
}
