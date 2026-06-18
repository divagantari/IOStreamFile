public class MainKontak {
    public static void main(String[] args) {
        BukuKontak buku = new BukuKontak();

        // Muat data lama dari file jika ada
        buku.muatDariBerkas();
        System.out.println();

        // 1. Menguji tambah data baru dengan format baru (Nama, Email)
        System.out.println("=== Menguji Tambah Kontak ===");
        buku.tambahKontak(new Kontak("Budi", "budi@email.com"));
        buku.tambahKontak(new Kontak("Andi", "andi@email.com"));
        System.out.println();

        // Menampilkan semua kontak setelah ditambah
        buku.tampilkanSemua();
        System.out.println();

        // 2. Menguji Soal 1: cariKontak(String nama)
        System.out.println("=== Menguji Pencarian Kontak ===");
        buku.cariKontak("Budi"); // Skenario ditemukan
        System.out.println();
        buku.cariKontak("Cika"); // Skenario tidak ditemukan
        System.out.println();

        // 3. Menguji Soal 3: hapusKontak(String nama)
        System.out.println("=== Menguji Penghapusan Kontak ===");
        buku.hapusKontak("Andi"); // Menghapus Andi dan otomatis simpan ke berkas
        System.out.println();

        // Memastikan ulang dengan menampilkan isi akhir kontak
        System.out.println("=== Isi Kontak Akhir ===");
        buku.tampilkanSemua();
    }
}