package com.finbup;

//Visibility
/*
1. Jika method atau attribut public secara eksplisit,
    maka subclass tidak boleh mengurangi visibility (diubah jadi private atau default).
2. Jika atribut dalam private secara eksplisit 
    maka subclass pun tidak bisa mengakses. 

3. Method atau atribut dengan final keywords akan diwariskan
4. Method atau atribut dengan access modifier final, tidak akan bisa di-override

5. Protected keyword, digunakan untuk menandai atribut atau method yang bisa diakses oleh child, 
    meskipun dia berbeda folder/directoriy, selama dia extends superclass, maka subclassnya akan 
    tetap bisa mengakses (tanpa harus ribet bikin setter dan getter)

   */

public class Main {
    public static void main(String[] args){
        System.out.println("tes");

        Hero hero1 = new Hero("Pascabowo", 100);
        IntelHero hero2 = new IntelHero("Dedy", 70);

        hero1.show();
        hero2.show();

        System.out.println(hero1.getHeatlh());
        
        hero1.setHealth(120);
        hero2.setHealth(400);
        
        System.out.println("Health diubah menjadi: " + hero1.getHeatlh());
        System.out.println("Health diubah menjadi: " + hero2.getHeatlh());

    }
}
