package com.veve.basic.Basic.Interface;

public class MediaPlayer implements Media{
    @Override
    public void start() {
        System.out.println("Start Music");
    }

    @Override
    public void stop() {
        System.out.println("Stop Music");
    }
}
