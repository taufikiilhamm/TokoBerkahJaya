package model;

/**
 * Model Penjualan - tb_penjualan
 */
public class Penjualan {

    private int idJual;
    private String noFaktur;
    private String tglTransaksi;
    private String idCustomer;
    private double totalBayar;
    private int idUser;

    // JOIN fields
    private String namaCustomer;
    private String namaUser;
    private int jumlahItem;

    public Penjualan() {}

    public int getIdJual() { return idJual; }
    public void setIdJual(int idJual) { this.idJual = idJual; }

    public String getNoFaktur() { return noFaktur; }
    public void setNoFaktur(String noFaktur) { this.noFaktur = noFaktur; }

    public String getTglTransaksi() { return tglTransaksi; }
    public void setTglTransaksi(String tglTransaksi) { this.tglTransaksi = tglTransaksi; }

    public String getIdCustomer() { return idCustomer; }
    public void setIdCustomer(String idCustomer) { this.idCustomer = idCustomer; }

    public double getTotalBayar() { return totalBayar; }
    public void setTotalBayar(double totalBayar) { this.totalBayar = totalBayar; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNamaCustomer() { return namaCustomer; }
    public void setNamaCustomer(String namaCustomer) { this.namaCustomer = namaCustomer; }

    public String getNamaUser() { return namaUser; }
    public void setNamaUser(String namaUser) { this.namaUser = namaUser; }

    public int getJumlahItem() { return jumlahItem; }
    public void setJumlahItem(int jumlahItem) { this.jumlahItem = jumlahItem; }
}
