import java.util.Scanner;

public class BelanjaBarangWaguri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System. in);
        System.out.println("Masukkan Nama Barang: ");
        String namaBarang = input.nextLine();
        System.out.println("Masukkan Harga Barang: ");
        double hargaBarang = input.nextDouble();
        System.out.println("Masukkan Nama Barang 2: ");
        String namaBarang2 = input.next();
        System.out.println("Masukkan Harga Barang: ");
        double hargaBarang2 = input.nextDouble();

        System.out.println("===========================");
        System.out.println("Nama Barang "+namaBarang);
        System.out.println("Harga Barang "+hargaBarang);
        System.out.println("Nama Barang "+namaBarang2);
        System.out.println("Harga Barang "+hargaBarang2);

    }
}
