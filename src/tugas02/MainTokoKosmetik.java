package tugas02;

public class MainTokoKosmetik {
    public static void main(String[] args) {

        // object 1 
        TokoKosmetik k1 = new TokoKosmetik();

        k1.create();

        // isi atribut  
        k1.namaProduk = "Cushion";
        k1.merek = "TimePhoria";
        k1.harga = 300000;

        k1.read();
        System.out.println("Kategori: " + k1.kategoriHarga());

        System.out.println();

        // object 2 (constructor isi)
        TokoKosmetik k2 = new TokoKosmetik("LipGloss", "Luxcrime", 79000);

        k2.read();
        System.out.println("Kategori: " + k2.kategoriHarga());
    }
}