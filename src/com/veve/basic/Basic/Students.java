package com.veve.basic.Basic;

public class Students {
    public static void main(String[] args) {
        Student veve=new Student(7,"veve",87);//creating a object
//        veve.rno=7;
//        veve.name="VEVE";
//        veve.marks=8.5f;
        System.out.println(veve.rno);
        System.out.println(veve.name);
        System.out.println(veve.marks);

        Student one=new Student();
        Student two=one;
        one.name="somethin something";
        System.out.println(two.name);

        //when a non primitive is final you cannot reassign it.
    }

}
//creating a class for every single student
class Student {
    int rno;
    String name;
    float marks = 90;

    //Perameterized constructor
    Student(int r, String n, float m) {
        this.rno = r;
        this.name = n;
        this.marks = m;
    }
    //Default constructor
    Student() {
        this.rno = 0;
        this.name = "unsigned";
        this.marks = 0.0f;


    }
}
class A{
    final int num=10;
    String name;

    A(String name){
        this.name=name;
    }
}
