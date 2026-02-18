package com.mycompany.soal1;

import java.util.Scanner;

public class Soal1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROGRAM OPERASI 3 PECAHAN ===");

        // Input pecahan pertama
        System.out.print("Masukkan pembilang pertama: ");
        double p1 = sc.nextDouble();
        System.out.print("Masukkan penyebut pertama: ");
        double s1 = sc.nextDouble();

        // Input pecahan kedua
        System.out.print("Masukkan pembilang kedua: ");
        double p2 = sc.nextDouble();
        System.out.print("Masukkan penyebut kedua: ");
        double s2 = sc.nextDouble();

        // Input pecahan ketiga
        System.out.print("Masukkan pembilang ketiga: ");
        double p3 = sc.nextDouble();
        System.out.print("Masukkan penyebut ketiga: ");
        double s3 = sc.nextDouble();

        // Proses
        if (s1 != 0 && s2 != 0 && s3 != 0) {

            double a = p1 / s1;
            double b = p2 / s2;
            double c = p3 / s3;

            double tambah = a + b + c;
            double kurang = a - b - c;
            double kali = a * b * c;
            double bagi = a / b / c;

            // Output
            System.out.println("\n=== HASIL ===");
            System.out.println("Penjumlahan = " + tambah);
            System.out.println("Pengurangan = " + kurang);
            System.out.println("Perkalian   = " + kali);
            System.out.println("Pembagian   = " + bagi);

        } else {
            System.out.println("Error: Penyebut tidak boleh nol!");
        }

        sc.close();
    }
}
