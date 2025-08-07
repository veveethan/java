package com.veve.basic.Basic.InheritanceExample;

public class User {
    String name;
    int id;
    int phoneno;

    User(String name,int id,int phoneno){
        this.name=name;
        this.id=id;
        this.phoneno=phoneno;
    }

    void  Info(){
        System.out.println("USER:" + name + " ID:" + id + " PHONENUMBER:" + phoneno);
    }

}
