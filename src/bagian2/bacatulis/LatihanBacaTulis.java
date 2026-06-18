import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class LatihanBacaTulis {
    public static void main(String[] args) {
        String namaBerkas = "hari.txt";

       
        System.out.println("=== Soal 1: Menulis 5 Hari dan Membaca Kembali ===");
        try {
           
            FileWriter fw = new FileWriter(namaBerkas);
            PrintWriter pw = new PrintWriter(fw);
            
            pw.println("Senin");
            pw.println("Selasa");
            pw.println("Rabu");
            pw.println("Kamis");
            pw.println("Jumat");
            
            pw.close(); 
            System.out.println("-> Berhasil menulis 5 nama hari ke '" + namaBerkas + "'.");
            
            
            System.out.println("-> Isi berkas saat ini:");
            bacaDanTampilkanBerkas(namaBerkas);
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan pada Soal 1: " + e.getMessage());
        }
        System.out.println(); // Pembatas visual

       
        System.out.println("=== Soal 2: Menambahkan (Append) 2 Hari ===");
        try {
            
            FileWriter fwAppend = new FileWriter(namaBerkas, true);
            PrintWriter pwAppend = new PrintWriter(fwAppend);
            
            pwAppend.println("Sabtu");
            pwAppend.println("Minggu");
            
            pwAppend.close();
            System.out.println("-> Berhasil menambahkan 2 hari tanpa menghapus isi sebelumnya.");
            
            
            System.out.println("-> Isi berkas terbaru:");
            bacaDanTampilkanBerkas(namaBerkas);
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan pada Soal 2: " + e.getMessage());
        }
        System.out.println();

        
        System.out.println("=== Soal 3: Menghitung Jumlah Baris ===");
        try {
            FileReader fr = new FileReader(namaBerkas);
            BufferedReader br = new BufferedReader(fr);
            
            int jumlahBaris = 0;
            while (br.readLine() != null) {
                jumlahBaris++;
            }
            br.close();
            
            System.out.println("-> Berhasil menganalisis berkas.");
            System.out.println("-> Jumlah baris yang ada di dalam '" + namaBerkas + "': " + jumlahBaris + " baris.");
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan pada Soal 3: " + e.getMessage());
        }
    }

    
    private static void bacaDanTampilkanBerkas(String namaFile) throws IOException {
        FileReader fr = new FileReader(namaFile);
        BufferedReader br = new BufferedReader(fr);
        
        String baris;
        while ((baris = br.readLine()) != null) {
            System.out.println("   " + baris);
        }
        br.close();
    }
}