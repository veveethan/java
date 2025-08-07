package com.veve.basic.Basic.Polymorphism;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Shapes shape= new Shapes();
        Shapes circle=new Circle();
        Shapes square=new Square();
        Shapes triangle=new Triangle();

        shape.area();
        circle.area();
        square.area();
        triangle.area();

    }
}
