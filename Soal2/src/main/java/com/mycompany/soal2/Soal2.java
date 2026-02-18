package com.mycompany.soal2;

import java.util.Scanner;

public class Soal2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     PROGRAM PENENTU HADIAH     ");
        System.out.println("=================================");

        System.out.print("Masukkan rangking kamu: ");
        int rangking = input.nextInt();

        System.out.print("Apakah kamu naik kelas? (true/false): ");
        boolean naikKelas = input.nextBoolean();

        boolean dapatHadiah = (rangking == 1) && (naikKelas);

        System.out.println("\n=== HASIL ===");

        if (dapatHadiah) {
            System.out.println("Selamat! Kamu mendapatkan hadiah 🎉");
        } else {
            System.out.println("Maaf, kamu belum mendapatkan hadiah.");
        }

        input.close();
    }
}
