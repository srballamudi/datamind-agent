package com.example.demo;

public class LamdaExample1 {
    @FunctionalInterface
    public interface paarams{
        void add(int a,int b);
    }

    public static void main(String[] args) {
        paarams addition =  (a,b)->System.out.println(a+b);
        addition.add(1,2);
    }
}
