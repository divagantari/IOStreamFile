import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class BukuKontak {
    private ArrayList<Kontak> daftarKontak = new ArrayList<>();
    private final String namaBerkas = "kontak.txt";

    // =================================================================
    // 1. Method cariKontak(String nama)
    // =================================================================
    public void cariKontak(String nama) {
        boolean ditemukan = false;
        for (Kontak k : daftarKontak) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                System.out.println("--- Kontak Ditemukan ---");
                k.info();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Pesan: Kontak dengan nama '" + nama + "' tidak ditemukan.");
        }
    }

    // =================================================================
    // 3. Method hapusKontak(String nama) + panggil simpanKeBerkas()
    // =================================================================
    public void hapusKontak(String nama) {
        boolean ditemukan = false;
        for (int i = 0; i < daftarKontak.size(); i++) {
            if (daftarKontak.get(i).getNama().equalsIgnoreCase(nama)) {
                daftarKontak.remove(i);
                System.out.println("-> Kontak '" + nama + "' berhasil dihapus dari daftar.");
                ditemukan = true;
                break;
            }
        }

        if (ditemukan) {
            // Panggil simpanKeBerkas agar perubahan ikut tersimpan di file
            simpanKeBerkas();
        } else {
            System.out.println("Pesan: Gagal menghapus, kontak '" + nama + "' tidak ditemukan.");
        }
    }

    // Method untuk menambah kontak baru ke dalam list (dan langsung disimpan)
    public void tambahKontak(Kontak k) {
        daftarKontak.add(k);
        simpanKeBerkas();
    }

    // Method untuk menyimpan seluruh list kontak ke dalam file teks
    public void simpanKeBerkas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Kontak k : daftarKontak) {
                pw.println(k.keBaris());
            }
            System.out.println("-> Perubahan berhasil disimpan ke berkas '" + namaBerkas + "'.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke berkas: " + e.getMessage());
        }
    }

    // =================================================================
    // 2. Menyesuaikan pemisahan pada muatDariBerkas menjadi beberapa bagian
    // =================================================================
    public void muatDariBerkas() {
        daftarKontak.clear(); // Bersihkan list lama sebelum memuat ulang
        try (BufferedReader br = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                // Memecah baris berdasarkan tanda koma (nama,email)
                String[] bagian = baris.split(",");
                if (bagian.length >= 2) {
                    String nama = bagian[0];
                    String email = bagian[1];
                    // Membuat objek kontak baru dan memasukkannya ke daftar
                    daftarKontak.add(new Kontak(nama, email));
                }
            }
            System.out.println("-> Berhasil memuat data dari berkas.");
        } catch (IOException e) {
            System.out.println("Berkas belum ada atau gagal dimuat. Memulai dengan daftar kosong.");
        }
    }

    // Tampilkan semua kontak yang ada di memori saat ini
    public void tampilkanSemua() {
        if (daftarKontak.isEmpty()) {
            System.out.println("Daftar kontak kosong.");
            return;
        }
        System.out.println("=== DAFTAR SEMUA KONTAK ===");
        for (Kontak k : daftarKontak) {
            k.info();
            System.out.println("-------------------------");
        }
    }
}