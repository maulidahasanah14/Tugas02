package tugas02;

public class TokoKosmetik {
    // atribut
    String namaProduk;
    String merek;
    int harga;

    // method 
    public boolean create() {
        return false;
    }

    public void read() {
        System.out.println("Nama Produk : " + namaProduk);
        System.out.println("Merek       : " + merek);
        System.out.println("Harga       : Rp " + harga);
    }

    public void update() {}
    public void delete() {}

    // function 
    public String kategoriHarga() {
        if (harga >= 100000) {
            return "Mahal";
        } else {
            return "Terjangkau";
        }
    }

    // procedure (void)
    public void tampilKategori() {
        System.out.println(kategoriHarga());
    }

    // constructor tanpa parameter
    public TokoKosmetik() {
        System.out.println("Constructor jalan");
    }

    // constructor dengan parameter
    public TokoKosmetik(String nama, String merk, int hrg) {
        this.namaProduk = nama;
        this.merek = merk;
        this.harga = hrg;
    }
}