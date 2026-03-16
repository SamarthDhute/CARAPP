package com.samarth;

import java.util.List;

public class Car {
    private Battery battery;
    private List<Tyre> tyres;
    private Engine engine;

//    public Battery getBattery() {
//        return battery;
//    }
//
//    public void setBattery(Battery battery) {
//        this.battery = battery;
//    }
//
//    public List<Tyre> getTyre() {
//        return tyres;
//    }
//
//    public void setTyres(List<Tyre> tyres) {
//        this.tyres= tyres;
//    }
//
//    public Engine getEngine() {
//        return engine;
//    }

//    public void setEngine(Engine engine) {
//        this.engine = engine;
//    }

    public Car(Battery battery,Engine engine,List<Tyre> tyres) {
        this.battery = battery;
        this.engine = engine;
        this.tyres= tyres;

    }

    public void start(){
        battery.supply();
        engine.start();

        for(Tyre tyre :tyres){
            tyre.rotate();
        }
        System.out.println("Car Is Running");
    }

}
