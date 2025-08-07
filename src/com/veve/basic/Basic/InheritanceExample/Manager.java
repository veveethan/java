package com.veve.basic.Basic.InheritanceExample;

public class Manager extends User{

    Manager(String name,int id,int phoneno){
        super(name, id, phoneno);
    }
    void mange(String name){
        System.out.println(name+" Your Booking is Conformed!..");
    }
}
