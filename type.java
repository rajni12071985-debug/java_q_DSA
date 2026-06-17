package com.pragati;

public class type {

    public static void main(String[] args){
       //**** PRIMITIVE TYPE ****//
        // byte - 1 [-128 to 127]
        // short -2
        // int - 4
        // long - 8
        // float - 8
        // double - 4
        // char - 2
        // boolean - 1 true/false

        byte age = 20;
        long num =  9794134633L;
        float pie = 3.14F;
        char letter ='*';
        boolean is_adult = true;

        //**** NON - PRIMITIVE *****//

        String name = " pragati ";
        System.out.println(name.length());

        // concatenation
        String name1 = "pragati";
        String name2 = "kesherwani";
        String name3 = name1 + " " + name2;
        System.out.println(name3);

        // CharAt

        String  name4 = "khu shi";
        System.out.println(name4.charAt(3));

        // Replace
          String  name5 = "sudipta";
          String  name6 = name5.replace('a','b');
        System.out.println(name6);

        // SubString

        String name7 = "pragati and its life journeyString";
        String  name8 = name7.substring(0,8);
        System.out.println(name8);

        // casting

        float price = 100;
        float final_price = 100 + (price*18)/100;

        System.out.println(final_price);


        int p = 100;
        int fp = 100 + (int)18.99;

        System.out.println(fp);



    }
}
