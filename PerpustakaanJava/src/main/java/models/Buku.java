package models;

public class Buku {
    // Deklarasi Properti (Gausah pake modifier dulu, setelah penjelasan modifier baru ditambahin)
    public String judul;
    protected String penulis;
    private int halaman;

    // Inisialisasi Constructor untuk Objek Buku
    public Buku(String judul, String penulis, int halaman) {
        this.judul = judul;
        this.penulis = penulis;
        this.halaman = halaman;
    }
    
    // Method untuk menampilkan data Buku
    public void infoBuku(){
        System.out.println("==============================");
        System.out.println("Judul Buku: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jmlh. Hal.: " + halaman);
    }
    
    // Ini Method menggunakan pointer this, jadi nge refer ke objek langsung (opsional aja)
//    public void infoBukuObjek(){
//        System.out.println("==============================");
//        System.out.println("Judul Buku: " + this.judul);
//        System.out.println("Penulis: " + this.penulis);
//        System.out.println("Jmlh. Hal.: " + this.halaman);
//        System.out.println("==============================");
//    }
}
