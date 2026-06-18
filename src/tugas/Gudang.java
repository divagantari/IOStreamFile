import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Gudang {
    private ArrayList<Barang> daftarBarang = new ArrayList<>();
    private final String namaBerkas = "barang.txt";

    public void tambahBarang(Barang b) {
        daftarBarang.add(b);
        System.out.println("-> Berhasil menambahkan barang: " + b.getNama());
    }

    public void tampilkanSemua() {
        if (daftarBarang.isEmpty()) {
            System.out.println("Gudang kosong, tidak ada data barang.");
            return;
        }
        System.out.println("\n========== DAFTAR BARANG DI GUDANG ==========");
        for (Barang b : daftarBarang) {
            b.info();
            System.out.println("---------------------------------------------");
        }
    }

    public void simpanKeBerkas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Barang b : daftarBarang) {
                pw.println(b.keBaris());
            }
            System.out.println("-> Semua data barang berhasil disimpan ke berkas '" + namaBerkas + "'.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke berkas: " + e.getMessage());
        }
    }

    public void muatDariBerkas() {
        daftarBarang.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] bagian = baris.split(",");
                if (bagian.length >= 3) {
                    String nama = bagian[0];
                    double harga = Double.parseDouble(bagian[1]);
                    int stok = Integer.parseInt(bagian[2]);
                    daftarBarang.add(new Barang(nama, harga, stok));
                }
            }
            System.out.println("-> Berhasil memuat data dari berkas '" + namaBerkas + "'.");
        } catch (IOException e) {
            System.out.println("Berkas teks belum ada atau gagal dimuat. Memulai dengan data kosong.");
        } catch (NumberFormatException e) {
            System.out.println("Kesalahan format data di dalam berkas: " + e.getMessage());
        }
    }

    public double totalNilai() {
        double total = 0;
        for (Barang b : daftarBarang) {
            total += b.getHarga() * b.getStok();
        }
        return total;
    }
}