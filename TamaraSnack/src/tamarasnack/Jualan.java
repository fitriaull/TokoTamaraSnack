/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tamarasnack;

/**
 * Interface untuk snack yang bisa dijual dan dicek stoknya.
 * @author rwidi
 */
public interface Jualan {
    void sell(int jumlah);  // Mengurangi stok saat dijual
    boolean checkStock();   // Cek apakah stok > 0 
}
