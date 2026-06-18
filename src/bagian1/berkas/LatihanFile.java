import java.io.File;
import java.io.IOException;

public class LatihanFile {
    public static void main(String[] args) {
       
        System.out.println("=== Soal 1 ===");
        File fileLaporan = new File("laporan.txt");
        
        if (fileLaporan.exists()) {
            System.out.println("Berkas 'laporan.txt' ditemukan.");
            System.out.println("Ukuran berkas: " + fileLaporan.length() + " byte");
        } else {
            System.out.println("Berkas 'laporan.txt' tidak ada.");
        }
        
        System.out.println();

        
        System.out.println("=== Soal 2 ===");
        File folderArsip = new File("arsip");
        
        if (folderArsip.mkdir()) {
            System.out.println("Folder 'arsip' berhasil dibuat!");
        } else {
            System.out.println("Folder 'arsip' gagal dibuat (mungkin sudah ada).");
        }
        
        System.out.println();

        
        System.out.println("=== Soal 3 ===");
        File fileSementara = new File("sementara.txt");
        
        try {
            
            if (fileSementara.createNewFile()) {
                System.out.println("Berkas 'sementara.txt' berhasil dibuat.");
            }
            
           
            System.out.println("Status keberadaan (sebelum hapus): " + fileSementara.exists());
            
            
            if (fileSementara.delete()) {
                System.out.println("Berkas 'sementara.txt' berhasil dihapus.");
            } else {
                System.out.println("Berkas 'sementara.txt' gagal dihapus.");
            }
            
            
            System.out.println("Status keberadaan (sesudah hapus): " + fileSementara.exists());
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}