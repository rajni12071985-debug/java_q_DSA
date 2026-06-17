package com.pragati.Reverse;
import java.util.Arrays;

public class anagramString {

    public static void main(String[] args){


    String str1 = "race";
    String str2 = "care";

    char [] arr1 = str1.toCharArray();
    char  [] arr2 = str2.toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

        System.out.println(arr1.equals(arr2));  // false kyuki arr ke numbers equate nhi hote vo memory location equate krta hai



        System.out.println(Arrays.equals(arr1 ,arr2));   // ye andar ka content dekhta hai

}}


