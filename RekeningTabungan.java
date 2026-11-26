/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rekeningtabungan.java;

public class RekeningTabungan{
    String norekening;
    String nama;
    double saldo;
    double bunga;

    // Constructor
    public RekeningTabungan(String norekening, String nama, double saldo, double bunga) {
        this.norekening = norekening;
        this.nama = nama;
        this.saldo = saldo;
        this.bunga = bunga;
    }

    // Method untuk menampilkan informasi tabungan
    public void tampilkanInfo() {
        System.out.println("No Rekening : " + norekening);
        System.out.println("Nama        : " + nama);
        System.out.println("Saldo       : " + saldo);
        System.out.println("Bunga       : " + bunga + "%");
    }

    // Method untuk menambah saldo (setor)
    public void setor(double jumlah) {
        saldo += jumlah;
    }

    // Method untuk menarik saldo (tarik)
    public void tarik(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
        } else {
            System.out.println("Saldo tidak mencukupi!");
        }
    }

    // Method untuk menghitung tambahan bunga
    public void tambahBunga() {
        saldo += (saldo * bunga / 100);
    }
}