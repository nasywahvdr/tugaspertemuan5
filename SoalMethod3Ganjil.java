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
public class SoalMethod3Ganjil {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();

        // Proses & Output
        if (n == 0) {
            System.out.println("0! = 1");
        } else {
            System.out.print(n + "! = ");
            for (int i = n; i >= 1; i--) {
                System.out.print(i);
                if (i > 1) {
                    System.out.print("*");
                }
            }
            int hasil = faktorial(n);
            System.out.println(" = " + hasil);
        }
    }

    // Method untuk menghitung faktorial
    public static int faktorial(int n) {
        int hasil = 1;
        for (int i = n; i >= 1; i--) {
            hasil *= i;
        }
        return hasil;
    }
}

