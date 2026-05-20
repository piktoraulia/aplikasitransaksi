public class TransaksiModel {
    private String namaBarang;
    private double harga;
    private int jumlah;
    private double bayar;

    // Setter dan Getter
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    public String getNamaBarang() { return namaBarang; }

    public void setHarga(double harga) { this.harga = harga; }
    public double getHarga() { return harga; }

    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public int getJumlah() { return jumlah; }

    public void setBayar(double bayar) { this.bayar = bayar; }
    public double getBayar() { return bayar; }

    // Logika Perhitungan
    public double hitungTotal() {
        return this.harga * this.jumlah;
    }

    public double hitungKembalian() {
        return this.bayar - hitungTotal();
    }
}