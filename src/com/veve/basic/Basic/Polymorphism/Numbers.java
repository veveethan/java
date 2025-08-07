package com.veve.basic.Basic.Polymorphism;

public class Numbers {
    int sum(int a,int b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b;
    }

    public static void main(String[] args) {
        Numbers num=new Numbers();
        num.sum(2,3);
        num.sum(1,3,7);
        System.out.println(num.sum(23,4));
    }
}
