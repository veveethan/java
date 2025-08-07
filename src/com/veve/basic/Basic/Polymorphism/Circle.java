package com.veve.basic.Basic.Polymorphism;

public class Circle extends Shapes{
    @Override//this is called anotation
        //this will run when the obj of Circle is created
    //hence it is overriding the parengt class
    void area(){
        System.out.println("Area is pie * r * r");
    }
}
