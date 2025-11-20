package perpustakaan;

import java.util.Scanner;

public class Perpustakaan {
    static String[] daftarBuku = {
        "Buku A",
        "Buku B", 
        "Buku C",
        "Buku D",
        "Buku E"
    };
    static boolean[] statusPinjam = new boolean[daftarBuku.length];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\nMenu Utama:");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                 case 1:
                    lihatDaftarBuku();
                    break;
                case 2:
                    pinjamBuku(sc);
                    break;
                case 3:
                    kembalikanBuku(sc);
                    break;
                case 4:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
                    break;
            }
        } while (pilihan != 4);

        sc.close();
    }

   static void lihatDaftarBuku() {
        System.out.println("\nDaftar Buku:");
        for (int i = 0; i < daftarBuku.length; i++) {
            String status = statusPinjam[i] ? "(Sedang dipinjam)" : "(Tersedia)";
            System.out.println((i + 1) + ". " + daftarBuku[i] + " " + status);
        }
    }

   static void pinjamBuku(Scanner sc) {
        lihatDaftarBuku();
        System.out.print("Masukkan nomor buku yang ingin dipinjam: ");
        int nomor = sc.nextInt();

        if (nomor < 1 || nomor > daftarBuku.length) {
            System.out.println("Nomor buku tidak valid!");
        } else if (statusPinjam[nomor - 1]) {
            System.out.println("Buku sudah dipinjam, pilih buku lain.");
        } else {
            statusPinjam[nomor - 1] = true;
            System.out.println("Buku berhasil dipinjam!");
        }
    }

    static void kembalikanBuku(Scanner sc) {
        System.out.print("Masukkan nomor buku yang ingin dikembalikan: ");
        int nomor = sc.nextInt();

        if (nomor < 1 || nomor > daftarBuku.length) {
            System.out.println("buku belum di pinjam");
        } else if (!statusPinjam[nomor - 1]) {
            System.out.println("Buku ini belum dipinjam!");
        } else {
            statusPinjam[nomor - 1] = false;
            System.out.println("Buku berhasil dikembalikan!");
        }
    }
}
