package com.veve.basic.Basic.AbstractExample;

public class Son extends Parent{

    public Son(int age) {
        super(age);
    }

    @Override
    void carrier() {
        System.out.println("Iam going to be a cricketer");
    }

    @Override
    void partner() {
        System.out.println("I love music");
    }
}
