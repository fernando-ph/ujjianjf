package org.juaracoding.ujianjf;

import java.util.Scanner;

public class Soal03 {
    public static void main(String[] args) {
        final int HARGA_WEEKDAY = 35000;
        final int HARGA_WEEKEND = 45000;
        final double DISKON = 0.10;

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah tiket yang dibeli: ");
        int jumlahTiket = input.nextInt();


        System.out.print("Masukkan jenis hari (weekday/weekend): ");
        String jenisHari = input.next();


        double totalHarga = 0;
        double hargaPerTiket = 0;

        if (jenisHari.equalsIgnoreCase("weekday")) {
            hargaPerTiket = HARGA_WEEKDAY;
        } else if (jenisHari.equalsIgnoreCase("weekend")) {
            hargaPerTiket = HARGA_WEEKEND;
        } else {
            System.out.println("Jenis hari tidak valid.");
            return;
        }

        totalHarga = jumlahTiket * hargaPerTiket;

        if (jumlahTiket > 5) {
            double jumlahDiskon = totalHarga * DISKON;
            totalHarga = totalHarga - jumlahDiskon;
            System.out.println("\nAnda mendapatkan diskon 10%!");
        }


        System.out.println("---------------------------------");
        System.out.println("Total harga tiket: Rp" + (int) totalHarga);
        System.out.println("---------------------------------");


        input.close();
    }
}
