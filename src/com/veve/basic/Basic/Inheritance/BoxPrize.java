package com.veve.basic.Basic.Inheritance;

public class BoxPrize extends BoxWeight{
    double cost;

    BoxPrize(){
        super();
        this.cost=-1;
    }
    //copy constructor
    BoxPrize(BoxPrize other){
        super(other);
        this.cost=other.cost;
    }
    BoxPrize(double l,double h,double w,double weight,double cost){
        super(l,h,w,weight);
        this.cost=cost;
    }
}
