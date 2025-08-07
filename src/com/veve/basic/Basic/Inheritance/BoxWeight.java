package com.veve.basic.Basic.Inheritance;

public class BoxWeight extends Box {
    double weight;

    BoxWeight() {
        this.weight = 99;
    }
    //copy constructor
    BoxWeight(BoxWeight other){
        super(other);
        weight= other.weight;
    }
BoxWeight(double l,double h,double w,double weight){
//        this.l=l;
//        this.h=h;
//        this.w=w;
         super(l,w,h);//used to access the values present in the parent class
        this.weight=weight;
}

}
