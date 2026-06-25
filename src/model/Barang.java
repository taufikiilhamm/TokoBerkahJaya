package model;

/**
 * Model Barang - tb_barang
 */
public class Barang {

    private String idBarang;
    private String idKategori;
    private String namaBarang;
    private String satuan;
    private double hargaJual;
    private int stok;
    private String namaKategori; // from JOIN

    public Barang() {}

    public Barang(String idBarang, String idKategori, String namaBarang,
                  String satuan, double hargaJual, int stok) {
        this.idBarang = idBarang;
        this.idKategori = idKategori;
        this.namaBarang = namaBarang;
        this.satuan = satuan;
        this.hargaJual = hargaJual;
        this.stok = stok;
    }

    public String getIdBarang() { return idBarang; }
    public void setIdBarang(String idBarang) { this.idBarang = idBarang; }

    public String getIdKategori() { return idKategori; }
    public void setIdKategori(String idKategori) { this.idKategori = idKategori; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public String getSatuan() { return satuan; }
    public void setSatuan(String satuan) { this.satuan = satuan; }

    public double getHargaJual() { return hargaJual; }
    public void setHargaJual(double hargaJual) { this.hargaJual = hargaJual; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String namaKategori) { this.namaKategori = namaKategori; }

    @Override
    public String toString() {
        return idBarang + " - " + namaBarang;
    }
}
