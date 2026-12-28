package com.finbup;

//Visibility
/*
1. Jika method atau attribut public secara eksplisit,
   maka subclass tidak boleh mengurangi visibility (diubah jadi private atau default).
2. Jika atribut dalam private secara eksplisit 
   maka subclass pun tidak bisa mengakses. */

public class Main {
    public static void main(String[] args){
        System.out.println("tes");

        Hero hero1 = new Hero("Pascabowo", 100);
        IntelHero hero2 = new IntelHero("Dedy", 70);

        hero1.show();
        hero2.show();

        System.out.println(hero1.getHeatlh());
    }
}
