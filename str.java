package com.pragati;

public class str {

    public static void Print_letter(String str){
        for(int i =0;i<str.length();i++){
            System.out.print(str.charAt(i) + " ");
        }
    }

    public static boolean palindrome(String str){
        for(int i = 0 ; i<str.length()/2; i++){
            if (str.charAt(i) != str.charAt(str.length()-1-i)){
              return false; }

        }

        return true;
    }

    public static void main(String[] args){
        String fullname = "pragati kesherwani";
        System.out.println(fullname.length());

        // concatination
        String firstname = "pragati";
        String lastname = "Kesherwani";
        System.out.println(firstname + " " + lastname);


        Print_letter(firstname);

        System.out.println( palindrome(firstname));



    }
}
