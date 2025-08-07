package com.veve.basic.Basic.AbstractExample;

public class Daughter extends Parent{

    public Daughter(int age) {
        super(age);
    }

    @Override
    void carrier() {
        System.out.println("I am going to be a doctor");
    }

    @Override
    void partner() {
        System.out.println("I love painting");
    }
}
