/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tamarasnack;

/**
 * Subclass untuk sistik bawang.
 * @author rwidi
 */
public class SistikBawang extends Snack {
    private String jenis;  // Misalnya: "Bawang Goreng"
    private String merek;  // Misalnya: "Thamara"
    private int berat;     // Dalam gram

    // Constructor berparameter
    public SistikBawang(String nama, double harga, int stok, String jenis, String merek, int berat) {
        super(nama, harga, stok);
        this.jenis = jenis;
        this.merek = merek;
        this.berat = berat;
    }

    // Getter dan Setter
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public String getMerek() { return merek; }
    public void setMerek(String merek) { this.merek = merek; }
    public int getBerat() { return berat; }
    public void setBerat(int berat) { this.berat = berat; }

    // Override displayInfo (polymorphism)
    @Override
    public void displayInfo() {
        System.out.println("Nama: " + getNama() + ", Harga: " + getHarga() + ", Stok: " + getStok() +
                           ", Jenis: " + jenis + ", Merek: " + merek + ", Berat: " + berat + "g");
    }

    // Override sell (kurangi stok)
    @Override
    public void sell(int jumlah) {
        if (checkStock() && getStok() >= jumlah) {
            setStok(getStok() - jumlah);
            System.out.println("Terjual " + jumlah + " " + getNama());
        } else {
            System.out.println("Stok tidak cukup!");
        }
    }

    // Override checkStock
    @Override
    public boolean checkStock() {
        return getStok() > 0;
    }
}
