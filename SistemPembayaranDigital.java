/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayarandigital;

/**
 *
 * @author LENOVO
 */
public class SistemPembayaranDigital {
    


public class Pengguna {
    private String nama;
    private String nomorHP;
    private String pin;
    private double saldo;

    public Pengguna(String nama, String nomorHP, String pin) {
        this.nama = nama;
        this.nomorHP = nomorHP;
        this.pin = pin;
        this.saldo = 0;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorHP() {
        return nomorHP;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean cekPin(String pin) {
        return this.pin.equals(pin);
    }

    public void tambahSaldo(double jumlah) {
        saldo += jumlah;
    }

    public boolean kurangiSaldo(double jumlah) {
        if (jumlah > 0 && saldo >= jumlah) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }
}
