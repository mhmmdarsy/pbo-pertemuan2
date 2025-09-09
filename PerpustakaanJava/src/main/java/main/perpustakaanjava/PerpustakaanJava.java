// CATATAN!!!!
// 1. Buat Objek Buku Dulu
// 2. Implementasi Objek Buku di main class
// 3. Buat Objek Mahasiswa
// 4. Implementasi penggabungan Kedua Objek
// NOTE: Bisa di-comment aja print out biar tampilan terminal bersih.

package main.perpustakaanjava;

import java.util.ArrayList;
import models.Buku;
import models.Mahasiswa;

public class PerpustakaanJava {

    public static void main(String[] args) {
        
        // ===== Ini contoh implementasi pembuatan objek =====
        Buku bukuSejarah = new Buku("Sejarah Perjuangan", "Munir", 126);
        
        bukuSejarah.infoBuku();
        // ===== ini contoh implementasi pembuatan objek =====
        
        
        // ===== Implementasi Objek + ArrayList =====
        //Deklarasikan ArrayList yang akan menyimpan objek buku
        ArrayList<Buku> daftarBuku = new ArrayList<>();
        
        // Tambahkan beberapa objek buku kedalam ArrayList
        daftarBuku.add(bukuSejarah);
        daftarBuku.add(new Buku("Ayat-Ayat Kiri", "Karl Marx", 119));
        daftarBuku.add(new Buku("Aksi Massa", "Tan Malaka", 123));
        
        // Tampilkan semua isi ArrayList
        System.out.println("=== Daftar Buku di Perpustakaan ===");
        for (Buku b : daftarBuku) {
            b.infoBuku();
        }
        
        // Tampilkan buku berdasarkan indeks (Bisa Passing Variabel atau ubah di parameter "get()" nya)
        int indexBuku;
        indexBuku = 1;
        
        System.out.println("||===== Buku Spesifik =====||");
        daftarBuku.get(indexBuku).infoBuku();
        // ===== Implementasi Objek + ArrayList =====
        
        
        // ===== Implementasi Kombinasi 2 Objek + ArrayList =====
        // Buat objek mahasiswa dari class Mahasiswa yang sudah diisi
        Mahasiswa m1 = new Mahasiswa("Budi", "2409116000");
        
        // Gunakan method pinjamBuku untuk menambahkan objek Buku kedalam ArrayList di class Mahasiswa
        // Menambahkan sesuai index
        m1.pinjamBuku(daftarBuku.get(0));
        m1.pinjamBuku(daftarBuku.get(2));
        
        // Gunakan method infoMahasiswa untuk melihat informasi dan implementasi ArrayList
        m1.infoMahasiswa();
        // ===== Implementasi Kombinasi 2 Objek + ArrayList =====
    }
}
