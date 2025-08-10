package org.juaracoding.ujianjf;

import java.util.Scanner;

public class Soal02 {
    public static void main(String[] args) {
        System.out.println("Masukkan Nama Film");
        Scanner d = new Scanner(System.in);
        String Nama =  d.nextLine();
        String hurufBesar = Nama.toUpperCase();
        System.out.println("Nama film dalam huruf besar \n" + hurufBesar);
        d.close();
    }
}
