package org.juaracoding.ujianjf;

import java.util.Scanner;

public class Soal04 {
    public static void main(String[] args) {
        String[] namafilm = new String[5];
        Scanner scan = new Scanner(System.in);

        for( int i = 1; i < namafilm.length; i++ ){
            System.out.print("masukkan nama film " + i + ": ");
            namafilm[i] = scan.nextLine();
        }

        System.out.println("film yang ingin ditonton");

        // This is the modified loop
        for( int i = 1; i < namafilm.length; i++ ){
            System.out.println(i + " " + namafilm[i]);

    }
}
}
