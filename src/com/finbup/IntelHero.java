package com.finbup;

//Public : Akan terbuka di mana pun
public class IntelHero extends Hero{

    IntelHero(String nama, double health){
        super(nama, health);
    }

    //Override getHealth()
    //Kalo di Hero.java (superclass) udah public, di sini juga wajib public

    /* public double getHealth(){
        return this.health; //Ini tidak mau karena yang di superclass private
    } */

    //Kita coba override method setHealth() //Tidak akan bisa dilakukan karena di superclass make final
    // void setHealth(double newHealth){
    //     System.out.println("Mencoba mengubah health");
    // }
}
