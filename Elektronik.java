

public class Elektronik extends Produk {
    private String masagaransi;
    private String merek;
    private static final double ppn = 0.11;

    public Elektronik(String nama,String merek, double harga, int stok, String masagaransi) {
        super(nama, harga, stok);
        this.masagaransi = masagaransi;
        this.merek = merek;
    }

    // Override method tampilData() untuk menampilkan informasi produk elektronik
    @Override
    public void tampilinInfo(){
        super.tampilinInfo();
        System.out.println("Masa Garansi: " + masagaransi);
        System.out.println("Merek: " + merek);
    }


    public void setMasagaransi(String masagaransi) {
        this.masagaransi = masagaransi;
    }

    public double hitungpajak(int jumlahbeli) {
        return hitungtotalharga(jumlahbeli) * ppn;
    }

    //versi2
    public double hitungpajak(int jumlah, double persenpajak) {
        return hitungtotalharga(jumlah) * persenpajak;
    }

    public double hitungsetelahpajak(int jumlah, double persenpajak) {
        return hitungtotalharga(jumlah) + hitungpajak(jumlah, persenpajak);
    }

}

