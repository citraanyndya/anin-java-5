import java.util.Scanner;
public class CM1_05 {

    //untuk menghitung nilai akhir, kita memakai double agar gampang dalam penghitungannya
    static double nilaiAkhir (double uts, double uas, double tugas) {
        return (uts * 0.3) + (uas * 0.4) + (tugas * 0.3); //dijadikan double
    }

    //ini bagian untuk mengkonversi ke nilai huruf, nilai setara dan kualifikasinya
    static String konversi (double n) {
        if (n > 80 && n <= 100)
            return "A (4) - Sangat Baik"; //return untuk mengembalikan nilai
        else if (n > 73 && n <= 80)
            return "B+ (3.5) - Lebih dari Baik";
        else if (n > 65 && n <= 73)
            return "B (3) - Baik";
        else if (n > 60 && n <= 65)
            return "C+ (2.5) - Lebih dari Cukup";
        else if (n > 50 && n <= 60)
            return "C (2) - Cukup";
        else if (n > 39 && n <= 50)
            return "D (1) - Kurang";
        else
            return "E (0) - Gagal";
    }

    //untuk menentukan lulus tidaknya berdasarkan nilai
    static String statusKelulusan (double nilai) {
        if (nilai >= 60)
            return "LULUS";
        else
            return "TIDAK LULUS";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //untuk input
        System.out.println("--- INPUT DATA MAHASISWA ---");
        System.out.print("NAMA : ");
        String nama = sc.nextLine();

        System.out.print("NIM : ");
        int nim = sc.nextInt();

        //input nilai
        System.out.println("\n--- MATA KULIAH 1 : Algoritma dan Pemrograman ---");
        System.out.print("Nilai UTS : ");
        double uts = sc.nextDouble();
        System.out.print("Nilai UAS : ");
        double uas = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double tugas = sc.nextDouble();

        //input nilai
        System.out.println("\n--- MATA KULIAH 2 : Struktur Data ---");
        System.out.print("Nilai UTS : ");
        double utss = sc.nextDouble();
        System.out.print("Nilai UAS : ");
        double uass = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double tugass = sc.nextDouble();

        //untuk menghitung nilai akhir, harus menyebutkan apa aja yang bakal dihitung
        double total = nilaiAkhir(uts, uas, tugass);
        double totall = nilaiAkhir(utss, uass, tugass);

        System.out.println("\n--- HASIL PENILAIAN AKADEMIK ---");
        System.out.println("Nama : " + nama);
        System.out.println("NIM  : " + nim);

        // Menampilkan hasil nilai untuk mata kuliah Algoritma dan Pemrograman
        System.out.println("\nMata Kuliah Algoritma dan Pemrograman"); // \n = baris baru, biar rapi
        System.out.println("Nilai Akhir : " + total); // Menampilkan nilai akhir dari perhitungan (UTS 30%, UAS 40%, Tugas 30%)
        System.out.println("Nilai Huruf : " + konversi(total)); // Memanggil fungsi konversi untuk ubah nilai angka ke huruf (A, B+, B, dst)
        System.out.println("Status : " + statusKelulusan(total)); // Menampilkan status LULUS atau TIDAK LULUS berdasarkan nilai akhir

        // Menampilkan hasil nilai untuk mata kuliah Struktur Data
        System.out.println("\nMata Kuliah Struktur Data"); // Baris baru + judul mata kuliah kedua
        System.out.println("Nilai Akhir : " + totall); // Menampilkan nilai akhir Struktur Data
        System.out.println("Nilai Huruf : " + konversi(totall)); // Menampilkan nilai huruf berdasarkan nilai akhir
        System.out.println("Status : " + statusKelulusan(totall)); // Menampilkan status LULUS atau TIDAK LULUS

        // Menampilkan judul bagian akhir: status kelulusan semester
        System.out.println("\n--- STATUS KELULUSAN SEMESTER ---");

        // Menghitung rata-rata dari dua nilai akhir mata kuliah
        double rataRata = (total + totall) / 2;
        System.out.println("Rata rata Semester : " + rataRata); // Menampilkan hasil rata-rata

        // Mengecek apakah kedua mata kuliah dinyatakan LULUS
        if (statusKelulusan(total).equals("LULUS") && statusKelulusan(totall).equals("LULUS")) {
        // Kalau dua-duanya LULUS, lanjut cek apakah rata-rata >= 70
        if (rataRata >= 70) {
        System.out.println("Status Semester : LULUS"); // Lulus semester
            } else {
        System.out.println("Status Semester : TIDAK LULUS (Nilai rata-rata < 70)"); // Tidak lulus karena nilai rata-rata kurang dari 70
        }
            } else {
        // Kalau salah satu atau dua-duanya TIDAK LULUS
        System.out.println("Status Semester : TIDAK LULUS");
        }
        sc.close();
    }
}
