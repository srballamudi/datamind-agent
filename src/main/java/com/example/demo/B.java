package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class B {

    private final C c;

    public B(C c) {
        this.c = c;
    }

    public void doBWork() {
        System.out.println("B is working...");
        c.doCWork();
    }
}
