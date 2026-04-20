

public class Elektronik extends Produk {
    private String masagaransi;

    public Elektronik(String nama, double harga, int stok, String masagaransi) {
        super(nama, harga, stok);
        this.masagaransi = masagaransi;
    }

    public void tampilData(){
        super.tampilkaninfo();
        System.out.println("Masa Garansi: " + masagaransi);
}
    public void setMasagaransi(String masagaransi) {
        this.masagaransi = masagaransi;
    }

}

