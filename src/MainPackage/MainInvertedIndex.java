package MainPackage;

import java.util.Scanner;

import SourcePackage.InvertedIndexBasic;
import SourcePackage.ReadFileCorpus;
import SourcePackage.Search;

public class MainInvertedIndex {

    public static void main(String[] args) { // Titik awal eksekusi saat program pertama kali dijalankan
        String path = "Koleksi"; // Menyimpan nama folder tempat kumpulan file dokumen berada

        // 1. Bangun index 
        ReadFileCorpus reader = new ReadFileCorpus(path); // Membuat objek pembaca dokumen yang diarahkan ke folder "Koleksi"
        InvertedIndexBasic cobaList = reader.loadIndex(); // Membaca semua file lalu menyusun daftar indeks kata ke variabel cobaList

        // 3. Proses pencarian 
        Search search = new Search(cobaList); // Membuat objek pencari dan memasukkan data indeks yang sudah jadi
        Scanner sc = new Scanner(System.in); // Menyiapkan alat untuk menangkap ketikan dari keyboard
        System.out.print("Masukkan keyword: "); // Menampilkan teks perintah input di layar tanpa pindah baris
        String query = sc.nextLine(); // Membaca satu baris penuh kata kunci yang diketik oleh user
        search.searchAnd(query); // Mencari dokumen yang memuat semua kata kunci tersebut (pencarian AND)();
        search.searchAnd(query);
    }
}