package com.veve.basic.Basic.InheritanceExample;

public class Passenger extends User{

    Passenger(String name,int id,int phoneno){
        super(name,id,phoneno);
    }
   void display(String pickup,String drop){
       System.out.println(name + " Started from "+ pickup +" to "+drop);
   }
}
