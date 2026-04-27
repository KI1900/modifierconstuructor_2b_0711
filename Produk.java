public class Produk {

    // atribute
    private String nama;

    private double harga;
    private int stok;

    // constructor
    public Produk(String nama, double harga, int stok) {
        this.nama = nama;

        this.harga = harga;
        this.stok = stok;
    }

    public double getharga() {
        return harga;
    }

    public String getnama() {
        return nama;
    }

    public int getstok() {
        return stok;
    }

    public void setharga(double harga) {
        this.harga = harga;
    }

    public void setstok(int stok) {
        this.stok = stok;
    }

    public double hitungtotalharga(int jumlahbeli) {
        return harga * jumlahbeli;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah > stok) {
            System.out.println("stok tidak cukip untuk mengurangi " + jumlah);
        } else {
            stok = stok - jumlah;
        }


    }
    public void beli(int jumlahbeli) {
        if (jumlahbeli <= 0) {
            System.out.println("jumlahbeli harus lebih dari 0");
            return;

        }
        if (jumlahbeli > stok) {
            System.out.println("stock " + nama + " tidak cukup! stock saat ini: " + stok);
            return;
        }
        stok = stok - jumlahbeli;
    
    
    
    
    }

    


    public void tampilinInfo() {
        System.out.println("Nama Produk: " + nama);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
        System.out.println("-----------------------------");
    }

}