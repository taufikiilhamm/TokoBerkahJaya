package model;

/**
 * Model Detail Penjualan - tb_detail_penjualan
 */
public class DetailPenjualan {

    private int idDetail;
    private int idJual;
    private String idBarang;
    private double hargaSatuan;
    private int jumlahBeli;
    private double subtotal;

    // JOIN fields
    private String namaBarang;

    public DetailPenjualan() {}

    public int getIdDetail() { return idDetail; }
    public void setIdDetail(int idDetail) { this.idDetail = idDetail; }

    public int getIdJual() { return idJual; }
    public void setIdJual(int idJual) { this.idJual = idJual; }

    public String getIdBarang() { return idBarang; }
    public void setIdBarang(String idBarang) { this.idBarang = idBarang; }

    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }

    public int getJumlahBeli() { return jumlahBeli; }
    public void setJumlahBeli(int jumlahBeli) { this.jumlahBeli = jumlahBeli; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
}
