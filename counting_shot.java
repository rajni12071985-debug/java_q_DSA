package com.pragati;

public class counting_shot {

    public static void countingsort(){

        int arr[] = {8,7,6,5,4,3,2};

        int max = arr[0];

        for(int i = 0 ; i<arr.length;i++){
            if(max< arr[i]){
                max = arr[i];
            }


            }
        int count [] = new int[max +1];
        for( int i = 0 ; i<arr.length; i++){
            count[arr[i]]++;

        }

        // sorting
         int j = 0;
        for(int i = 0; i<count.length; i++){
            while(count[i]>0){

                arr[j] =i;
                j++;

                count[i]--;

            }
        }

    }
}
