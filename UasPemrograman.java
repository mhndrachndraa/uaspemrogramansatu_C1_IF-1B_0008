import java.util.Scanner;

public class UasPemrograman {
    static Scanner input = new Scanner(System.in);
    static int jumlahData = 0;

    static String[] namaPeminjam = new String[2];
    static String[] judulBuku = new String[2];
    static String[] jenisAnggota = new String[2];
    static int[] lamaPinjam = new int[2];
    static double[] totalBiaya = new double[2];
    static String[] kategori = new String[2];

    public void catatPeminjaman() {
        System.out.println("Masukan Data Peminjaman");
        if (jumlahData >= 3) {
            System.out.println("Maaf Data Yang Tersedia Cuma Ada 2");
            return;
        }

       
        for (int x = 0; x < 2; x++) {
            System.out.println("Data ke-" + (x + 1));
            System.out.print("Nama Peminjam: ");
            namaPeminjam[x] = input.nextLine();
            System.out.print("Judul Buku: ");
            judulBuku[x] = input.nextLine();
            System.out.print("Total Hari Peminjaman: ");
            lamaPinjam[x] = input.nextInt(); 
            input.nextLine(); 
            System.out.println("Jenis Anggota (Siswa/Mahasiswa/Umum): ");
            jenisAnggota[x] = input.nextLine();

            double biayaPerhari = 0;
            if (jenisAnggota[x].equalsIgnoreCase("Siswa")) {
                biayaPerhari = 1000;
            } else if (jenisAnggota[x].equalsIgnoreCase("Mahasiswa")) {
                biayaPerhari = 1500;
            } else {
                biayaPerhari = 2000;
                jenisAnggota[x] = "Umum"; 
            }

            double total = biayaPerhari * lamaPinjam[x];
            
            
            if (lamaPinjam[x] > 7) {
                double diskon = total * 0.10; 
                total = total - diskon;
            }
            
            totalBiaya[x] = total;

           
            if (total < 10000) {
                kategori[x] = "Hemat";
            } else if (total >= 10000 && total <= 20000) {
                kategori[x] = "Standar";
            } else {
                kategori[x] = "Mewahh";
            }
            jumlahData++; 
            System.out.println("Data Telah Berhasil Disimpan, Biaya: " + total );
        }
    }
    
    public void tampilkanData() {
        System.out.println("Data Seluruh Peminjam Buku");
        if (jumlahData == 0) {
            System.out.println("Data Belum Ter-Input");
        } else {
            for (int x = 0; x < jumlahData; x++) {
                System.out.println((x + 1) + "Nama: " + namaPeminjam[x]);
                System.out.println("Judul Buku: " + judulBuku[x]);
                System.out.println("Lama Pinjam: " + lamaPinjam[x]);
                System.out.println("Biaya: " + totalBiaya[x]);
                System.out.println("Status: " + jenisAnggota[x]);
            }
        }
    }

    public void menampilkanRingkasanPeminjaman() {
        System.out.println("Ringkasan Peminjaman ");
        if (jumlahData == 0) {
            System.out.println("Maaf, Data Belum Di-inputkan");
            return;
        }
        double totalPendapatan = 0;
        int siswa = 0;
        int mahasiswa = 0;
        int umum = 0;

        for (int x = 0; x < jumlahData; x++) {
            totalPendapatan += totalBiaya[x]; 
            if (jenisAnggota[x].equalsIgnoreCase("Siswa")) {
                siswa++;
            } else if (jenisAnggota[x].equalsIgnoreCase("Mahasiswa")) {
                mahasiswa++;
            } else {
                umum++;
            }
        }
        
        System.out.println("Total Pendapatan:" + totalPendapatan);
        System.out.println("Total Peminjaman Yang Dilakukan Siswa:" + siswa);
        System.out.println("Total Peminjaman Yang Dilakukan Mahasiswa: " + mahasiswa);
        System.out.println("Total Peminjaman Yang Dilakukan Umum: " + umum);
    }

    
    public static void main(String[] args) {
        int pilihan = 0;
        String ulang = "ya";
        UasPemrograman obj = new UasPemrograman();

        
        while (ulang.equalsIgnoreCase("ya")) { 
            System.out.println("Sistem Peminjaman Buku Perpustakaan");
            System.out.println("1. Mencatat Peminjaman Buku");
            System.out.println("2. Menampilkan Seluruh Data");
            System.out.println("3. Menampilkan Ringkasan Peminjaman");
            System.out.println("4. Keluar Dari Program");
            System.out.print("Pilih menu (1-4): ");
            
            pilihan = input.nextInt();
            input.nextLine(); 

            switch (pilihan) {
                case 1:
                    obj.catatPeminjaman();
                    break;
                case 2:
                    obj.tampilkanData();
                    break;
                case 3:
                    obj.menampilkanRingkasanPeminjaman();
                    break;
                case 4:
                    System.out.println("Terima kasih Telah Menggunakan Program ini");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Pilihan Tidak Tersedia");
            }
            System.out.print("Apakah Anda ingin kembali ke menu utama (ya/tidak): ");
            ulang = input.next();
        }
    }
}