 class Makanan extends Produk {
    private String expired;
    private String kategori;

    public Makanan(String nama, double harga, int stok, String expired, String kategori) {
        super(nama, harga, stok);
        this.expired = expired;
        this.kategori = kategori;
    }

    @Override
    public void tampilinInfo(){
        super.tampilinInfo();
        System.out.println("Tanggal Kadaluarsa: " + expired);
        System.out.println("Kategori: " + kategori);
    }

    public void setExpired(String expired) {
        this.expired = expired;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    //versi1
    public double hitungdiskon(int jumlahbeli) {
        if (jumlahbeli >= 10) return hitungtotalharga(jumlahbeli)* 0.5;
        return 0;
    }
    //versi2
    public double hitungdiskon(int jumlahbeli, double persendiskon) {
        return hitungtotalharga(jumlahbeli) * persendiskon;
    }

    public double hitungpajak(int jumlah, double persenpajak) {
        return hitungtotalharga(jumlah) * persenpajak;
    }
    public double hitunghargasetekahdiskon(int jumlah) {
        return hitungtotalharga(jumlah) - hitungdiskon(jumlah);
    }
}

