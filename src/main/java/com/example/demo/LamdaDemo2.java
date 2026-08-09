package com.example.demo;

interface MyLambda
{
    public void display();
}

class UseLambda
{
    public void callLambda(MyLambda ml)
    {
        ml.display();
    }
}

class Demo
{
    public void method1(){
        UseLambda ul=new UseLambda();
        //ul.callLambda(()->{System.err.println("hi");});

        UseLambda ul1 = new UseLambda();
        ul1.callLambda(()->{System.err.println("hi");});

    }
}
public class LamdaDemo2 {

    public static void main(String[] args) {
        Demo d=new Demo();
        d.method1();
    }

}