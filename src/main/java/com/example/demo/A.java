package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class A {

    private final B b;

    public A(B b){this.b=b;}

    public void doAWork(){

        System.out.println("A is working");

    }


}
