/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemkasir;

/**
 *
 * @author LENOVO
 */


import java.util.ArrayList;
import produk.java.Produk;

public class Transaksi {

    private String nomorTransaksi;
    private ArrayList<ItemTransaksi> keranjang;

    public Transaksi(String nomorTransaksi) {
        this.nomorTransaksi = nomorTransaksi;
        this.keranjang = new ArrayList<>();
    }

    public String getNomorTransaksi() {
        return nomorTransaksi;
    }

    public void tambahItem(Produk produk, int jumlah) {

        if (produk == null) {
            System.out.println("Produk tidak ditemukan!");
            return;
        }

        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0!");
            return;
        }

        if (jumlah > produk.getStok()) {
            System.out.println("Stok tidak mencukupi!");
            return;
        }

        produk.kurangiStok(jumlah);

        ItemTransaksi item =
                new ItemTransaksi(produk, jumlah);

        keranjang.add(item);

        System.out.println("Produk berhasil ditambahkan!");
    }

    public double hitungTotal() {

        double total = 0;

        for (ItemTransaksi item : keranjang) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void tampilkanKeranjang() {

        System.out.println("\n===== KERANJANG BELANJA =====");

        if (keranjang.isEmpty()) {
            System.out.println("Keranjang masih kosong!");
            return;
        }

        for (ItemTransaksi item : keranjang) {

            System.out.println(
                    "Nama Produk : "
                    + item.getProduk().getNama());

            System.out.println(
                    "Jumlah      : "
                    + item.getJumlah());

            System.out.println(
                    "Subtotal    : "
                    + item.getSubtotal());

            System.out.println("----------------------------");
        }

        System.out.println("Total : " + hitungTotal());
    }

    public void cetakStruk(double diskon) {

        if (keranjang.isEmpty()) {
            System.out.println("Keranjang masih kosong!");
            return;
        }

        if (diskon < 0 || diskon > 100) {
            System.out.println("Diskon tidak valid!");
            return;
        }

        double total = hitungTotal();
        double potongan = total * diskon / 100;
        double totalBayar = total - potongan;

        System.out.println("\n================================");
        System.out.println("          STRUK BELANJA         ");
        System.out.println("================================");

        System.out.println("Nomor Transaksi : " + nomorTransaksi);

        for (ItemTransaksi item : keranjang) {

            System.out.println("Produk : "
                    + item.getProduk().getNama());

            System.out.println("Jumlah : "
                    + item.getJumlah());

            System.out.println("Subtotal : "
                    + item.getSubtotal());

            System.out.println("--------------------------------");
        }

        System.out.println("Total Belanja : " + total);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Potongan      : " + potongan);
        System.out.println("Total Bayar   : " + totalBayar);

        System.out.println("================================");
        System.out.println("       TERIMA KASIH             ");
        System.out.println("================================");
    }

    private static class ItemTransaksi {

        private Produk produk;
        private int jumlah;

        public ItemTransaksi(Produk produk, int jumlah) {
            this.produk = produk;
            this.jumlah = jumlah;
        }

        public Produk getProduk() {
            return produk;
        }

        public int getJumlah() {
            return jumlah;
        }

        public double getSubtotal() {
            return produk.getHarga() * jumlah;
        }
    }
}