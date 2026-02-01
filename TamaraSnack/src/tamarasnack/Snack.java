/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tamarasnack;

/**
 * Abstract class untuk semua jenis snack
 * @author rwidi
 */
public abstract class Snack implements Jualan {
    private String nama;
    private double harga;
    private int stok;

    // Constructor berparameter
    public Snack(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter (encapsulation)
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    // Method tambahan 1: Cek apakah tersedia
    public boolean isAvailable() {
        return stok > 0;
    }

    // Method tambahan 2: Hitung total harga untuk jumlah tertentu
    public double calculateTotal(int jumlah) {
        return harga * jumlah;
    }

    // Abstract method (polymorphism: akan di-override di subclass)
    public abstract void displayInfo();

    // Implementasi interface Jualan (abstract di sini, di-override di subclass)
    @Override
    public abstract void sell(int jumlah);

    @Override
    public abstract boolean checkStock();
}
    

