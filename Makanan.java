 
 
 class Makanan extends Produk {
    private String expired;

    public Makanan(String nama, double harga, int stok, String expired) {
        super(nama, harga, stok);
        this.expired = expired;
    }

    public void tampilData(){
        super.tampilkaninfo();
        System.out.println("Tanggal Kadaluarsa: " + expired);
}
    public void setExpired(String expired) {
        this.expired = expired;
    }

}

