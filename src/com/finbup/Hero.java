package com.finbup;

public class Hero {
    public String nama;
    private double health;

    Hero(String nama, double health){
        this.nama = nama;
        this.health = health;
    }

    //Getter
    public double getHeatlh(){
        return this.health;
    }

    void show(){
        System.out.println("Nama Hero\t: " + this.nama);
        System.out.println("Health\t\t: " + this.health);
    }
}
