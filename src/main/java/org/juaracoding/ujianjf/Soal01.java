package org.juaracoding.ujianjf;

import java.util.Scanner;

public class Soal01 {
    public static void main(String[] args) {
        System.out.println("masukkan nama film");
        Scanner c = new Scanner(System.in);
        String namafilm = c.nextLine();
        Scanner b = new Scanner(System.in);
        System.out.println("masukkan harga tiket");
        int jummlahtiket = b.nextInt();
        Scanner ck = new Scanner(System.in);
        System.out.println("masukkan jumlah tiket");
        int hargatiket = ck.nextInt();

        System.out.println(namafilm);
        System.out.println(jummlahtiket);
        System.out.println(hargatiket);
        c.close();
        b.close();
        ck.close();
    }
}
