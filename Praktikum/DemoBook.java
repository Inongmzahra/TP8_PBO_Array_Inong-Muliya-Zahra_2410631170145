/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum;

import java.util.Scanner;
/**
 *
 * @author inongmzahra
 */
public class DemoBook {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
         Book[] koleksi = new Book[5];
        koleksi[0] = new Book("Aroma Karsa", "Dewi Lestari", "2018", false);
        koleksi[1] = new Book("Negeri 5 Menara", "Ahmad Fuadi", "2009", false);
        koleksi[2] = new Book("Gadis Kretek", "Ratih Kumala", "2012", false);
        koleksi[3] = new Book("Pulang", "Leila S. Chudori", "1965", false);
        koleksi[4] = new Book("The Alchemist", "Paulo Coelho", "1988", false);

        int pilihan;
		
	do {
            System.out.println("\n===== SISTEM PERPUSTAKAAN =====");
            System.out.println("1. Lihat Semua Buku");
            System.out.println("2. Cari Buku Berdasarkan Judul");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            
            switch (pilihan) {
                case 1:
                    System.out.println("\n--- Daftar Book ---");
                    for(Book b : koleksi) {
                        System.out.println("Judul       : " + b.judul);
                        System.out.println("Penulis     : " + b.penulis);
                        System.out.println("Tahun Terbit: " + b.tahunTerbit);
                        System.out.println("-------------------------------\n");
                        }
                    System.out.println("Tekan Enter Untuk Melanjutkan...");
                    input.nextLine();
                    break;

                case 2:
                    System.out.print("Masukkan Judul Buku Yang Dicari: ");
                    String cari = input.nextLine();
                    boolean ditemukan = false;
                    for (Book b : koleksi) {
                        if (b.judul.equalsIgnoreCase(cari)) {
                            b.tampilkanDataBuku();
                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Buku Tidak Ditemukan!");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan Judul Buku Yang Akan Dipinjam: ");
                    String pinjam = input.nextLine();
                    boolean ada = false;
                     for (Book b : koleksi) {
                        if (b.judul.equalsIgnoreCase(pinjam)) {
                            ada = true;
                            if (b.isBooked) {
                                System.out.println("Buku Telah Dipinjam!");
                            } else {
                                b.isBooked = true;
                                System.out.println("Buku \"" + b.judul + "\" Berhasil Dipinjam!");
                            }
                            break;
                        }
                    }
                    if (!ada) {
                        System.out.println("Buku Tidak Ditemukan!");
                    }

                    break;
                    
                case 4:
                    System.out.print("Masukkan Judul Buku Yang Akan Dikembalikan: ");
                    String kembali = input.nextLine();
                    boolean ditemukanKembali = false;
                    for (Book b : koleksi) {
                        if (b.judul.equalsIgnoreCase(kembali)) {
                            ditemukanKembali = true;
                            if (b.isBooked) {
                                b.isBooked = false;
                                System.out.println("Buku \"" + b.judul + "\" Telah Dikembalikan.");
                            } else {
                                System.out.println("Buku Belum Dipinjam.");
                            }
                            break;
                        }
                    }
                    if (!ditemukanKembali) {
                        System.out.println("Buku Tidak Ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Keluar Dari Sistem...");
                    break;

                default:
                    System.out.println("Pilihan Invalid!");
            }

        } while (pilihan != 0);
        input.close();
    }
}