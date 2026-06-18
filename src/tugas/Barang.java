public class Barang {
    private String nama;
    private double harga;
    private int stok;

    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void info() {
        System.out.printf("Nama Barang : %s%n", nama);
        System.out.printf("Harga       : Rp%,.2f%n", harga);
        System.out.printf("Stok        : %d unit%n", stok);
    }

    public String keBaris() {
        return nama + "," + harga + "," + stok;
    }
}