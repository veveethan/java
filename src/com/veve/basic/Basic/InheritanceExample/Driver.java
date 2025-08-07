package com.veve.basic.Basic.InheritanceExample;

public class Driver extends User{
    String vechNo;
    String Dname;

    Driver(String name,int id,int phoneno,String vechNo){
        super(name,id,phoneno);
        this.vechNo=vechNo;
        this.Dname=Dname;
    }
    void accepted(String Dname){
        System.out.println(Dname+" accepted a ride.vechicleNo:"+vechNo);
    }
}
