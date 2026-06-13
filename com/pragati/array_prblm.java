package com.pragati;

public class array_prblm {


    public static String menu(String key){

      String Mymenu []={"dosa","chilli panner","veg thali","chole bhature"};

        for(int i = 0; i< Mymenu.length; i++){
            if(Mymenu[i] == key){
                System.out.println("Avilable");
            }

        }

       return (String)"Notavilable";


    }

    public static void main(String[] args){


        String key = "chilli potato";

       menu("chilli potato");

    }
}
