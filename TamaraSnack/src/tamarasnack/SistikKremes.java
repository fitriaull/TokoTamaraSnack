/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tamarasnack;

/**
 * Subclass untuk sistik kremes dengan rasa enum.
 * @author rwidi
 */
public class SistikKremes extends Snack {
    private Rasa rasa;  // Enum: PEDAS, BALADO, dll.
    private String merek;
    private int berat;

    public SistikKremes(String nama, double harga, int stok, Rasa rasa, String merek, int berat) {
        super(nama, harga, stok);
        this.rasa = rasa;
        this.merek = merek;
        this.berat = berat;
    }

    // Getter dan Setter
    public Rasa getRasa() { return rasa; }
    public void setRasa(Rasa rasa) { this.rasa = rasa; }
    public String getMerek() { return merek; }
    public void setMerek(String merek) { this.merek = merek; }
    public int getBerat() { return berat; }
    public void setBerat(int berat) { this.berat = berat; }

    @Override
    public void displayInfo() {
        System.out.println("Nama: " + getNama() + ", Harga: " + getHarga() + ", Stok: " + getStok() +
                           ", Rasa: " + rasa + ", Merek: " + merek + ", Berat: " + berat + "g");
    }

    @Override
    public void sell(int jumlah) {
        if (checkStock() && getStok() >= jumlah) {
            setStok(getStok() - jumlah);
            System.out.println("Terjual " + jumlah + " " + getNama());
        } else {
            System.out.println("Stok tidak cukup!");
        }
    }

    @Override
    public boolean checkStock() {
        return getStok() > 0;
    }
}