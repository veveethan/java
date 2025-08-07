package com.veve.basic.Basic.InheritanceExample;

public class Main {
    public static void main(String[] args) {
        Passenger p=new Passenger("veve",101,1234567890);
        p.Info();
        Driver d=new Driver("veve",101,12345678,"TN473003");
        d.accepted("Varun");
        Manager m=new Manager("veve",101,123456);
        m.mange("veve");
        p.display("tiruppur","erode");
        
    }
}
