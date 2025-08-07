package com.veve.basic.Basic.Interface;

public class Main {
    public static void main(String[] args) {
//        Car car=new Car();
//        car.start();
//        car.stop();
//        car.acc();
//        car.brake();
//        MediaPlayer mp=new MediaPlayer();
//        mp.start();
        NiceCar car=new NiceCar();
        car.start();
        car.StartMusic();
        car.UpgradeEngine(new ElectricEngine());
        car.start();
    }
}
