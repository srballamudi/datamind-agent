package com.example.demo;



public class LamdaExamples {

    VoidWithTwoParameters addition =  (a, b)->System.out.println(a+b);;

    //addition.calculateAndPrint(3,2);


    public static void main(String[] args) {
        LamdaExamples obj = new LamdaExamples();
        obj.addition.calculateAndPrint(3,2);
    }
}
