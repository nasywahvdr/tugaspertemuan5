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
public class SoalMethod1Ganjil {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();

        // Proses & Output
        int hasil = hitungDeret(N);
        System.out.print("Deret: ");
        for (int i = 1; i <= N; i++) {
            System.out.print(i);
            if (i < N) {
                System.out.print("+");
            }
        }
        System.out.println(" = " + hasil);
    }

    // Method untuk menghitung deret
    public static int hitungDeret(int N) {
        int jumlah = 0;
        for (int i = 1; i <= N; i++) {
            jumlah += i;
        }
        return jumlah;
    }
}
