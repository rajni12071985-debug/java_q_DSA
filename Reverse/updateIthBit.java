package com.pragati.Reverse;

public class updateIthBit {

    public static int Update( int n , int i , int bit ){
        int Bit = ~(1<<i);
        int BitMask = 1<<i;

        if(bit == 1){
            return n | BitMask;
        }
        else{
            return n & Bit;
        }

    }

    public static void main(String[] args){

        int n =15;
        int i = 2;
        int bit = 1 ;
        System.out.println(Update(n,i,bit));

    }
}
