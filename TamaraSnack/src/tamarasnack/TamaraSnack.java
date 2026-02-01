/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tamarasnack;

import java.util.Scanner;
/**
 * Class utama untuk menjalankan aplikasi toko Thamara Snack.
 * Menangani menu console dan interaksi dengan Toko.
 * @author rwidi
 */
public class TamaraSnack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Toko toko = new Toko();  // Inisialisasi toko (akan load data dari file jika ada)

        while (true) {
            System.out.println("\n=== Menu Toko Thamara Snack ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Cek Status Data");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(scanner.nextLine());  // Wrapper Class untuk validasi input int
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            switch (pilihan) {
                case 1:  // Tambah Data
                    System.out.print("Jenis snack (1: SistikBawang, 2: SistikKeju, 3: SistikKremes): ");
                    int jenis = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Harga: ");
                    double harga = Double.parseDouble(scanner.nextLine());  // Wrapper Class untuk double
                    System.out.print("Stok: ");
                    int stok = Integer.parseInt(scanner.nextLine());

                    if (jenis == 1) {
                        System.out.print("Jenis (mis: Bawang Goreng): ");
                        String jenisSnack = scanner.nextLine();
                        System.out.print("Merek: ");
                        String merek = scanner.nextLine();
                        System.out.print("Berat (gram): ");
                        int berat = Integer.parseInt(scanner.nextLine());
                        toko.addSnack(new SistikBawang(nama, harga, stok, jenisSnack, merek, berat));
                    } else if (jenis == 2) {
                        System.out.print("Jenis (mis: Keju Cheddar): ");
                        String jenisSnack = scanner.nextLine();
                        System.out.print("Merek: ");
                        String merek = scanner.nextLine();
                        System.out.print("Berat (gram): ");
                        int berat = Integer.parseInt(scanner.nextLine());
                        toko.addSnack(new SistikKeju(nama, harga, stok, jenisSnack, merek, berat));
                    } else if (jenis == 3) {
                        System.out.print("Rasa (PEDA, BALADO, KEJU, ASIN, MIX): ");
                        Rasa rasa = Rasa.valueOf(scanner.nextLine().toUpperCase());  // Enum digunakan
                        System.out.print("Merek: ");
                        String merek = scanner.nextLine();
                        System.out.print("Berat (gram): ");
                        int berat = Integer.parseInt(scanner.nextLine());
                        toko.addSnack(new SistikKremes(nama, harga, stok, rasa, merek, berat));
                    } else {
                        System.out.println("Jenis tidak valid!");
                    }
                    break;

                case 2:  // Tampilkan Data
                    toko.displayAll();
                    break;

                case 3:  // Cari Data
                    System.out.print("Nama snack yang dicari: ");
                    String cariNama = scanner.nextLine();
                    Snack found = toko.search(cariNama);
                    if (found != null) {
                        found.displayInfo();  // Polymorphism: panggil method dari superclass/interface
                    } else {
                        System.out.println("Snack tidak ditemukan.");
                    }
                    break;

                case 4:  // Ubah Data
                    System.out.print("Nama snack yang diubah: ");
                    String ubahNama = scanner.nextLine();
                    System.out.print("Harga baru: ");
                    double hargaBaru = Double.parseDouble(scanner.nextLine());
                    System.out.print("Stok baru: ");
                    int stokBaru = Integer.parseInt(scanner.nextLine());
                    toko.update(ubahNama, hargaBaru, stokBaru);
                    break;

                case 5:  // Cek Status Data
                    System.out.print("Nama snack yang dicek: ");
                    String cekNama = scanner.nextLine();
                    toko.checkStatus(cekNama);
                    break;

                case 6:  // Keluar
                    toko.saveToFile();  // Simpan data ke file sebelum keluar
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
    
    

