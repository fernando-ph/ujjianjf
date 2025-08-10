package org.juaracoding.ujianjf;

import java.util.Scanner;

public class Soal05 {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
        int[] film = new int[5];
        int totalhargatiket = 0;

        System.out.println("Masukkan 5 film :");
        for (int i = 0; i < 5; i++) {
            System.out.print("Harga tiket film ke " + (i + 1) + ": ");
            film[i] = d.nextInt();
        }

        // Menjumlahkan elemen-elemen array
        for (int i = 0; i < 5; i++) {
            totalhargatiket += film[i];
        }

        System.out.println("total harga tiket: " + totalhargatiket);

        d.close();
    }
}
