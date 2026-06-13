package com.pragati;




public class Sub_array {


    public static void main(str[] args){




        int array[] = {-1,-2,-3,-4,-5};

        int max = array[0];



        for(int i=0; i<array.length; i++){

            int start = i;
            for(int j =i; j<array.length; j++){
                int end = j;
                int sum = 0;
                for(int k = i; k<=j; k++){
                    System.out.print(array[k]+" ");

                    sum = sum+array[k];



                }
                System.out.println();

                System.out.println("sum of array " + sum);

                if(max<sum){
                    max = sum;

                }


            }
        }

        System.out.println("Maximum sum = " +max);


    }
}
