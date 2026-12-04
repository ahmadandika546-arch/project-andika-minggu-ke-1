package com.juaracoding;

public class StringEquality {
    public static void main(String[] args) {
        String expectedTitle = "Dashboard Nasabah";
        // String hasil tangkapan dari browser / scanner
        String actualTitle = new String("Dashboard Nasabah");

        // X SALAH: Membandingkan alamat memori object
        System.out.println("Hasil (==) : " + (actualTitle == expectedTitle)); // FALSE!

        // BENAR: Membandingkan isi konten karakter (Case-Sensitive)
        System.out.println("Hasil (.equals) : " + actualTitle.equals(expectedTitle)); // TRUE

        // BENAR: Mengabaikan huruf besar/kecil (Case-Insensitive)
        String inputRole = "admin";
        System.out.println("Hasil (.equalsIgnoreCase): " + inputRole.equalsIgnoreCase("ADMIN")); // TRUE
    }
}