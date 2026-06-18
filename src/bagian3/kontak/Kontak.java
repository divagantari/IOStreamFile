public class Kontak {
    private String nama;
    private String email;
    
    public Kontak(String nama, String email) {
        this.nama = nama;
        this.email = email;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String keBaris() {
        return nama + ";" + email;
    }
    
    public String info() {
        return nama + "-" + email;
    }
}
