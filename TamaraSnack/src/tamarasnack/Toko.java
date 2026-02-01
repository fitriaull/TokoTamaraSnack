/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tamarasnack;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class relasi untuk toko yang mengelola daftar snack.
 */

public class Toko {
    private List<Snack> snacks;

    public Toko() {
        snacks = new ArrayList<>();
        loadFromFile();  // Load data saat inisialisasi
    }

    // Tambah snack
    public void addSnack(Snack snack) {
        snacks.add(snack);
    }

    // Tampilkan semua (polymorphism: panggil displayInfo() tanpa tahu subclass)
    public void displayAll() {
        if (snacks.isEmpty()) {
            System.out.println("Tidak ada snack.");
            return;
        }
        for (Snack s : snacks) {
            s.displayInfo();  // Polymorphism
        }
    }

    // Cari snack berdasarkan nama
    public Snack search(String nama) {
        for (Snack s : snacks) {
            if (s.getNama().equalsIgnoreCase(nama)) {
                return s;
            }
        }
        return null;
    }

    // Ubah data snack
    public void update(String nama, double hargaBaru, int stokBaru) {
        Snack s = search(nama);
        if (s != null) {
            s.setHarga(hargaBaru);
            s.setStok(stokBaru);
            System.out.println("Data " + nama + " diperbarui.");
        } else {
            System.out.println("Snack tidak ditemukan.");
        }
    }

    // Cek status (apakah tersedia)
    public void checkStatus(String nama) {
        Snack s = search(nama);
        if (s != null) {
            if (s.isAvailable()) {
                System.out.println(nama + " tersedia.");
            } else {
                System.out.println(nama + " tidak tersedia (stok habis).");
            }
        } else {
            System.out.println("Snack tidak ditemukan.");
        }
    }

    // File Handling: Simpan ke file
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("snacks.txt"))) {
            for (Snack s : snacks) {
                // Format sederhana: nama,harga,stok,jenis/merek/berat,rasa (jika ada)
                String line = s.getNama() + "," + s.getHarga() + "," + s.getStok();
                if (s instanceof SistikBawang) {
                    SistikBawang sb = (SistikBawang) s;
                    line += "," + sb.getJenis() + "," + sb.getMerek() + "," + sb.getBerat() + ",BAWANG";
                } else if (s instanceof SistikKeju) {
                    SistikKeju sk = (SistikKeju) s;
                    line += "," + sk.getJenis() + "," + sk.getMerek() + "," + sk.getBerat() + ",KEJU";
                } else if (s instanceof SistikKremes) {
                    SistikKremes skr = (SistikKremes) s;
                    line += "," + skr.getRasa() + "," + skr.getMerek() + "," + skr.getBerat() + ",KREMES";
                }
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Data disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Error menyimpan file: " + e.getMessage());
        }
    }

          // File Handling: Baca dari file
    private void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("snacks.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7) {  // Pastikan ada minimal 7 bagian: nama,harga,stok,jenis/rasa,merek,berat,tipe
                    String nama = parts[0];
                    double harga = Double.parseDouble(parts[1]);
                    int stok = Integer.parseInt(parts[2]);
                    String jenisAtauRasa = parts[3];  // Untuk bawang/keju: jenis; untuk kremes: rasa (akan di-parse ke enum)
                    String merek = parts[4];
                    int berat = Integer.parseInt(parts[5]);
                    String tipe = parts[6];  // "BAWANG", "KEJU", atau "KREMES"

                    // Buat objek berdasarkan tipe
                    if ("BAWANG".equals(tipe)) {
                        snacks.add(new SistikBawang(nama, harga, stok, jenisAtauRasa, merek, berat));
                    } else if ("KEJU".equals(tipe)) {
                        snacks.add(new SistikKeju(nama, harga, stok, jenisAtauRasa, merek, berat));
                    } else if ("KREMES".equals(tipe)) {
                        Rasa rasa = Rasa.valueOf(jenisAtauRasa.toUpperCase());  // Parse string ke enum
                        snacks.add(new SistikKremes(nama, harga, stok, rasa, merek, berat));
                    }
                }
            }
            System.out.println("Data dimuat dari file.");
        } catch (IOException e) {
            System.out.println("File tidak ditemukan atau error membaca: " + e.getMessage() + ". Memulai dengan data kosong.");
        } catch (Exception e) {  // Diperbaiki: Gunakan Exception untuk menangkap NumberFormatException dan IllegalArgumentException
            System.out.println("Error parsing data dari file: " + e.getMessage() + ". Beberapa data mungkin tidak dimuat.");
        }
    }
}