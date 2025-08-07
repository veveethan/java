package com.veve.basic.Basic.Inheritance;

public class BoxColour extends BoxPrize{
    String colour;

    BoxColour(){
        super();
        this.colour="blue";
    }
    BoxColour(BoxColour other){
        super(other);
        this.colour=other.colour;
    }
    BoxColour(double l,double h,double w,double weight,double cost, String colour){
        super(l,w,h,weight,cost);
        this.colour=colour;
    }
}
