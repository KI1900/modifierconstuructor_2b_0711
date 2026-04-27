
public class Main {
    public static void main(String[] args) {

        Elektronik Laptop = new Elektronik("laptop Asus", "Asus", 8500000, 10, "2 tahun");
      Elektronik Hp = new Elektronik("HP iphone", "iphone", 5000000, 15, "1 tahun");
       Makanan Indomie = new Makanan("Indomie  Goreng", 35000, 100, "2023-12-31", "Mie Instan");
       Makanan Roti = new Makanan("Sari roti", 4000, 500, "2023-10-15", "Roti Tawar");
      

        // overriding satu nama unntuk semua
        System.out.println("---INFO PRODUK---");
        Laptop.tampilinInfo();
        Hp.tampilinInfo();
        Indomie.tampilinInfo();
        Roti.tampilinInfo();

        // overloading hitungPajak
        System.out.println("\n---HITUNG PAJAK ELEKTRONIK---");

        //VERSI 1 - PAJAK DENGAN PAJAK STANDART
        double pajakLaptop = Laptop.hitungpajak(1);
         System.out.println("Laptop x1 (PPN standart 11%)");
         System.out.println("subtotal: " + Laptop.hitungtotalharga(1));
         System.out.println("Pajak: " + pajakLaptop);
         System.out.println("Total : Rp" + (Laptop.hitungtotalharga(1) + pajakLaptop));

         //versi2 - pajak custom 5 %
         double pajakHPCustom = Hp.hitungpajak(1, 0.05);
         System.out.println("\nHP x1 (PPN custom 5%)");
         System.out.println("subtotal : Rp" + Hp.hitungtotalharga(1));
         System.out.println("Pajak: " + pajakHPCustom);
         System.out.println("Total : Rp" + (Hp.hitungtotalharga(1) + pajakHPCustom));

          //overloading 
         System.out.println("\n---HITUNG DISKON MAKANAN---");
         System.out.println("indomie x10 (diskon otomatis)" );
         System.out.println("subtotal : Rp" + Indomie.hitungtotalharga(10));
         System.out.println("Diskon: Rp" + Indomie.hitungdiskon(10));
         System.out.println("Total : Rp" + (Indomie.hitungtotalharga(10) - Indomie.hitungdiskon(10)));
         
          //versi 2 
            System.out.println("\nSari roti x20 (diskon custom 10%)");
            System.out.println("subtotal : Rp" + Roti.hitungtotalharga(20));
            System.out.println("Diskon: Rp" + Roti.hitungdiskon(20, 0.1));
            System.out.println("Total : Rp" + (Roti.hitungtotalharga(20) - Roti.hitungdiskon(20, 0.1)));

            //Transaksi
            System.out.println("\n---TRANSAKSI PEMBELIAN---");
            Laptop.beli(1);
            Indomie.beli(2);
            Roti.beli(5);
            System.out.println("Stok laptop setelah pembelian: " + Laptop.getstok());
            System.out.println("Stok indomie setelah pembelian: " + Indomie.getstok());
            System.out.println("Stok roti setelah pembelian: " + Roti.getstok());

    }}