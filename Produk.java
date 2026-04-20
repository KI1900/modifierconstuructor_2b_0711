

public class Produk {
        private String nama;
        protected double harga;
        public int stok;

        public Produk(String nama, double harga, int stok) {
            this.nama = nama;
            this.harga = harga;
            this.stok = stok;
        }

        public double getHarga() {
            return harga;
        }
        public int getStok() {
            return stok;
        }
        public String getNama() {
            return nama;
        }
        public void setStok(int stok) {
            this.stok = stok;
        }
        public void setHarga(double harga) {
            this.harga = harga;
        }
        public void kurangistok(int jumlah) {
            if (jumlah > stok) {
                System.out.println("Stok tidak cukup untuk mengurangi " + jumlah + " produk.");
            } else {
            stok = stok - jumlah;
            }
        }


        public void tampilkaninfo() {
            System.out.println("Nama Produk: " + nama);
            System.out.println("Harga: " + harga);
            System.out.println("Stok: " + stok);
            System.out.println("-----------------------------");

        }
}
//modifierconstuructor_2b_711