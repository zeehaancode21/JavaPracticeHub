package com.example.demo.JavaConcepts.WorkingWithStringOrArray;

public class ReverseStringMethods {
    public static void main(String[] args) {
        String str="hello";
        StringBuffer sb= new StringBuffer(str);

        System.out.println(sb.reverse());

       char[] str2=str.toCharArray();
       for (int i = str.length()-1; i >=0 ; i--) {
           System.out.print(str2[i]+" ");
       }
       for (int i = str.length()-1; i >= 0; i--) {
           System.out.print(str.charAt(i));
       }

    }
}
