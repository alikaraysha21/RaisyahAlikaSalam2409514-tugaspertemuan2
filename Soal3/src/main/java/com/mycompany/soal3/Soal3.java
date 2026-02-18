package com.mycompany.soal3;

public class Soal3 {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   PROGRAM PENJUMLAHAN ASCII    ");
        System.out.println("=================================");

        char huruf1 = 'A';
        char huruf2 = 'B';

        int ascii1 = (int) huruf1;
        int ascii2 = (int) huruf2;

        int jumlah = ascii1 + ascii2;

        System.out.println("ASCII " + huruf1 + " = " + ascii1);
        System.out.println("ASCII " + huruf2 + " = " + ascii2);
        System.out.println("Jumlah ASCII = " + jumlah);
    }
}
