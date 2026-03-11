/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nasywah2405589.tugaspertemuan5;

import java.util.Scanner;

/**
 *
 * @author Neyrin
 */
public class SoalMethod2Ganjil {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();
        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        // Proses & Output
        System.out.print("Bilangan ganjil: ");
        int jumlah = tampilkanGanjil(batasAwal, batasAkhir);
        System.out.println("\nBanyaknya bilangan ganjil: " + jumlah);
    }

    // Method untuk menampilkan bilangan ganjil
    public static int tampilkanGanjil(int batasAwal, int batasAkhir) {
        int jumlah = 0;
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
                jumlah++;
            }
        }
        return jumlah;
    }
}
