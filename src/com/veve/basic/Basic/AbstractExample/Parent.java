package com.veve.basic.Basic.AbstractExample;

public  abstract class Parent {

    int age=30;
    final int values;
    public Parent(int age) {
        this.age = age;
        values=87654;
    }

    abstract void carrier();
    abstract void partner();
}
