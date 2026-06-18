// Nama : Marchella Diva Gantari
// NPM  : 2410010642

public class MainTugas {
    public static void main(String[] args) {
        
        System.out.println("=== DATA KATEGORI TOKO ===");
        // PERBAIKAN: Menggunakan kurung kurawal {...} bukan kurung siku [...]
        String[] kategori = {"Elektronik", "Pakaian", "Makanan & Minuman", "Peralatan Rumah"};
        
        for (int i = 0; i < kategori.length; i++) {
            System.out.println((i + 1) + ". " + kategori[i]);
        }
        System.out.println("==========================\n");

        Gudang gudangToko = new Gudang();

        System.out.println("=== 1. Mengisi Data Barang Awal ===");
        // PERBAIKAN: Menggunakan .0 untuk tipe data double/harga agar tidak bentrok dengan parameter stok
        gudangToko.tambahBarang(new Barang("Laptop ASUS Vivobook", 8500000.0, 5));
        gudangToko.tambahBarang(new Barang("Smartphone Samsung A54", 5200000.0, 10));
        gudangToko.tambahBarang(new Barang("Mouse Wireless Logitech", 150000.0, 25));
        gudangToko.tambahBarang(new Barang("Keyboard Mechanical", 450000.0, 12));
        gudangToko.tambahBarang(new Barang("Monitor LED 24 Inch", 1850000.0, 7));

        gudangToko.simpanKeBerkas();
        
        gudangToko.tampilkanSemua();
        System.out.printf("Total Nilai Persediaan Awal: Rp%,.2f%n", gudangToko.totalNilai());
        System.out.println("=============================================\n");

        System.out.println("=== 2. Simulasi Membuka Aplikasi Kembali (Gudang Baru) ===");
        Gudang gudangBaru = new Gudang();
        
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();
        
        System.out.printf("Total Nilai Persediaan dari Berkas: Rp%,.2f%n", gudangBaru.totalNilai());
        System.out.println("=============================================");
    }
}