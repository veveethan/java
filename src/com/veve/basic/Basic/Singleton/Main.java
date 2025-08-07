package com.veve.basic.Basic.Singleton;
//import com.veve.basic.Basic.Access.A;

public class Main {
    public static void main(String[] args) {
        SingletonExample obj1 = SingletonExample.getInstance(); // first call, object created
        SingletonExample obj2 = SingletonExample.getInstance(); // second call, same object returned
//
        obj1.ShowMessage();
        obj2.ShowMessage();
//
        System.out.println(obj1 == obj2); // true — both are same object
//      A obj=new A(23,"VEVE");
//        System.out.println(obj.num);
    }
}
