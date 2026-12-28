<!-- HEADER BANNER -->
<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:0d1117,50:1f2937,100:e34c26&height=200&section=header&text=Java%20OOP%20:%20Inheritance%20Modifiers&fontSize=36&fontColor=ffffff&fontAlignY=38&desc=Final,%20Public,%20Protected,%20and%20Private%20Keywords&descAlignY=58&descSize=18" alt="Header Banner" />
</p>

<!-- BADGES -->
<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Badge" />
  <img src="https://img.shields.io/badge/Topic-OOP%20Inheritance-1f2937?style=for-the-badge" alt="OOP Badge" />
  <img src="https://img.shields.io/badge/Module-24-00599C?style=for-the-badge" alt="Module Badge" />
  <img src="https://img.shields.io/badge/Source-Kelas%20Terbuka-red?style=for-the-badge" alt="Source Badge" />
</p>

---

## Ringkasan Materi

Dalam pemrograman berorientasi objek (OOP) pada Java, khususnya konsep **Inheritance (Pewarisan)**, pengendalian hak akses (*access modifier*) dan pembatasan modifikasi (*non-access modifier*) sangat penting untuk menjaga enkapsulasi dan struktur kode.

Materi ini mencakup pembahasan mengenai:
- **`public`**
- **`protected`**
- **`private`**
- **`final`**

---

## Tabel Perbandingan Access Modifier

| Modifier | Class yang Sama | Package yang Sama | Subclass (Beda Package) | Class Lain (Beda Package) |
| :--- | :---: | :---: | :---: | :---: |
| **`public`** | Ya | Ya | Ya | Ya |
| **`protected`** | Ya | Ya | Ya | Tidak |
| *(default / no modifier)* | Ya | Ya | Tidak | Tidak |
| **`private`** | Ya | Tidak | Tidak | Tidak |

---

## Penjelasan Keyword

### 1. `public`
Member (atribut atau method) dengan modifier `public` memiliki tingkat akses paling terbuka. Dapat diakses dari class mana saja, baik dalam package yang sama maupun berbeda, termasuk oleh subclass dan objek di luar hierarki pewarisan.

### 2. `protected`
Member dengan modifier `protected` dirancang khusus untuk mendukung konsep pewarisan (*inheritance*).
- Dapat diakses dari dalam class yang sama.
- Dapat diakses oleh class lain dalam package yang sama.
- Dapat diakses oleh **subclass**, meskipun berada di package yang berbeda.
- Tidak dapat diakses oleh class biasa di luar package yang bukan merupakan subclass.

### 3. `private`
Member dengan modifier `private` memiliki tingkat akses paling ketat. Hanya dapat diakses dari dalam class tempat member tersebut dideklarasikan. Subclass tidak dapat mengakses atribut atau method `private` milik superclass secara langsung (harus melalui method *getter/setter* jika disediakan).

### 4. `final`
Keyword `final` digunakan untuk mengunci nilai, method, atau class agar tidak dapat diubah atau ditimpa dalam proses pewarisan:
- **`final` pada Variable/Atribut**: Nilai menjadi konstan dan tidak dapat diubah setelah diinisialisasi.
- **`final` pada Method**: Method tidak dapat di-*override* oleh subclass.
- **`final` pada Class**: Class tidak dapat diturunkan (*extend*) oleh class lain.

---

## Contoh Implementasi Kode

```text
src/
└── com/
    └── tutorial/
        ├── Main.java
        ├── Hero.java
        └── HeroStrength.java
```

```java
// File: src/com/tutorial/Hero.java
package com.tutorial;

public class Hero {
    public String name;
    protected double health;
    private String secretCode;

    public Hero(String name, double health) {
        this.name = name;
        this.health = health;
        this.secretCode = "H-001";
    }

    public String getSecretCode() {
        return this.secretCode;
    }

    public final void displayIdentity() {
        System.out.println("Nama Hero : " + this.name);
        System.out.println("Health    : " + this.health);
    }

    public void display() {
        System.out.println(this.name + " mempunyai health " + this.health);
    }
}

// File: src/com/tutorial/HeroStrength.java
package com.tutorial;

public class HeroStrength extends Hero {
    
    public HeroStrength(String name, double health) {
        super(name, health);
    }

    // Dapat mengakses 'health' secara langsung karena bersifat protected
    public void addHealth(double bonus) {
        this.health += bonus;
    }

    // Override method non-final diizinkan
    @Override
    public void display() {
        System.out.println("[STRENGTH] " + this.name + " | Health: " + this.health);
    }

    // CATATAN:
    // Method displayIdentity() tidak dapat di-override karena bersifat final.
    // Atribut secretCode tidak dapat diakses langsung karena bersifat private.
}

// File: src/com/tutorial/Main.java
package com.tutorial;

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Tanjiro", 100);
        HeroStrength hero2 = new HeroStrength("Inosuke", 120);

        hero1.display();
        hero2.displayIdentity();
        
        hero2.addHealth(30);
        hero2.display();

        // Mengakses atribut private melalui public getter
        System.out.println("Kode Rahasia: " + hero1.getSecretCode());
    }
}
```

---

## Output Terminal

```text
Tanjiro mempunyai health 100.0
Nama Hero : Inosuke
Health    : 120.0
[STRENGTH] Inosuke | Health: 150.0
Kode Rahasia: H-001
```

---

## Cara Menjalankan

```bash
# Kompilasi kode sumber
javac -d bin src/com/tutorial/*.java

# Jalankan program
java -cp bin com.tutorial.Main
```

---

<!-- FOOTER BANNER -->
<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:e34c26,50:1f2937,100:0d1117&height=120&section=footer" alt="Footer Banner" />
</p>