package com.pragati.Reverse;

public class StringQ {

    public static int Findvovel(String str){

        int count = 0 ;

        for (int i = 0 ; i<str.length() ; i++){
            int vovel = str.charAt(i);
            if(vovel == 'a' ||vovel == 'e'|| vovel == 'i'
            || vovel == 'o'|| vovel == 'u'){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args){
        String str = "AeiouAB";

      //  System.out.println(Findvovel(str));

        String name = "Pragati".replace("a" ,"");
        System.out.println(name);
    }
}
