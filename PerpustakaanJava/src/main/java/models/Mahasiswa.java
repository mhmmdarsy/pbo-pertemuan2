package models;

import java.util.ArrayList;

public class Mahasiswa {
    // Deklarasi Properti (ArrayList bisa jadi properti juga)
    public String nim;
    public String nama;
    public ArrayList<Buku> bukuDipinjam;

    // Buat objek Mahasiswa
    // (Properti ArrayList tidak dimasukkan ke dalam parameter karena berdasarkan konsep "mahasiswa tidak
    //  harus meminjam buku(opsional)" isi default nya null, jadi di-inisialisasi di constructor saja)
    // **TAPI BISA DIMASUKKAN KE PARAMETER, SESUAIKAN SAMA STUDI KASUS AJA**
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.bukuDipinjam = new ArrayList<>();
    }
    
    // Buat method untuk menambahkan objek Buku ke dalam ArrayList peminjaman mahasiswa
    public void pinjamBuku(Buku buku) {
        bukuDipinjam.add(buku);
        System.out.println(nama + " meminjam buku: " + buku.judul);
    }
    
    // buat Method untuk menampilkan data mahasiswa serta buku pinjaman
    // (Kode-nya agak gabungan biar recall pemahaman mereka pertemuan sebelumnya)
    public void infoMahasiswa() {
        System.out.println("||=================================||");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("NIM            : " + nim);
        System.out.println("Daftar Buku yang Dipinjam:");
        
        if (bukuDipinjam.isEmpty()) {
            System.out.println("Belum ada buku yang dipinjam.");
        } else {
            for (Buku b : bukuDipinjam) {
                b.infoBuku();
            }
        }
        System.out.println("||=================================||");
    }
    
    // Kalau sudah selesai baru lanjut ke main class untuk implementasi.
    
    
    
}
