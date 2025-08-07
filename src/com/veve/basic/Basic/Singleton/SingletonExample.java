package com.veve.basic.Basic.Singleton;

public class SingletonExample {
    private static SingletonExample instance;

    private SingletonExample(){
        System.out.println("Singleton object Createt");
    }
    public static SingletonExample getInstance(){
        if(instance==null){
            instance=new SingletonExample();
        }
        return instance;
    }
    public void ShowMessage(){
        System.out.println("Hellow from Singleton");
    }
}
