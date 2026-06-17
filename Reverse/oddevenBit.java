package com.pragati.Reverse;

public class oddevenBit {


    public static  void odd_even(int n){
        int Bitmask = 1 ;

        if( (n & Bitmask) ==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }




    public static void main( String[] args){
        int n = 5;
        odd_even(n);
    }
}
