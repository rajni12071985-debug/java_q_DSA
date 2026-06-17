//1. String Pool and intern()
//Definition

//String Pool Java ka ek special memory area hai jahan duplicate String objects ko store hone se bachaya jata hai.

//Agar same String pehle se pool me hai, to Java naya object nahi banata, usi purane object ka reference de deta hai.


// STRING BUFFER

// StringBuffer is a mutable sequence of characters used to create and modify strings efficiently without creating new objects repeatedly.


package com.pragati.Reverse;

public class String_pool_bufffer {

    public static void main(String [ ] args){
        String s1 = new String("Hello");

        String s2 = s1.intern();

        String s3 = "Hello";




        System.out.println(s2 == s3);




        // STRING BUFFER


        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");
        System.out.println(sb);

        sb.insert(4, " Language");
        System.out.println(sb);

        sb.delete(4, 13);
        System.out.println(sb);

        sb.replace(5, 16, "Coding");
        System.out.println(sb);

        System.out.println(sb.length());

        System.out.println(sb.charAt(2));

        sb.reverse();
        System.out.println(sb);
    }


}
