package com.pragati.Reverse;

public class CleatIthBit {

    public static int ClearBit( int n , int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }


    public static void main (String[] args){
        int n = 15 ;
        int i = 2 ;
        System.out.println( ClearBit(n , i));
    }
}
