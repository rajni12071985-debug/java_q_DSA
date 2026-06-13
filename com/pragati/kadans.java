package com.pragati;

public class kadans {

    public static void kadans(int num[]){

        int max = num[0];

        int cs = 0;

        for(int i= 0 ; i<num.length;i++){
            cs = cs + num[i];

            if(cs<0){
                cs = 0;

            }
            if(max<cs){
                max = cs;
            }
        }
        System.out.println(max);




    }



    public static void main(str[] args){


        int num [] = {-3,-6,-1};

        kadans(num);


    }
}
