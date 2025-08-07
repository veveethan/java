package com.veve.basic.Basic.Inheritance;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
//        Box box1=new Box();//-->compile time polymorphism
////        Box box2=new Box(box1);//calling copy constructor
//        System.out.println(box1.l+" "+box1.h+" "+box1.w);
        BoxWeight box3=new BoxWeight(10,20,30,40);
        System.out.println(box3.h+","+box3.l+" "+box3.w+" "+box3.weight);

        BoxWeight box4=new BoxWeight(box3);
        System.out.println(box4.l);

//        BoxWeight box5=new BoxWeight();
//        System.out.println(box5.weight);


//        BoxWeight box6=new Box(1);
//        System.out.println(box6.l);// child class cannot be reference to parent class

//        BoxPrize box7=new BoxPrize(2.3,3.4,4.5,5.6,900);
//        System.out.println(box7.cost);

//        BoxColour box8=new BoxColour();
//            System.out.println(box8.l);
        }
    }

