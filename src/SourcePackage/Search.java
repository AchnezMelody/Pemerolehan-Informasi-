package SourcePackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.lucene.analysis.id.IndonesianStemmer;


// Membuat cetakan Search untuk melakukan pencarian kata di dalam indeks
public class Search {

    // Menyimpan data indeks kata dan dokumen yang sudah dibuat sebelumnya
    private final InvertedIndexBasic invertedIndex;
    // Menyiapkan alat untuk mengubah kata berimbuhan menjadi kata dasar
    private final IndonesianStemmer stemmer = new IndonesianStemmer();

    // Menyimpan daftar kata umum (stopword) yang akan diabaikan saat pencarian
    private final Set<String> stopword = new HashSet<>(Arrays.asList(
            "yang", "di", "ke", "dari", "dan", "atau",
            "untuk", "dengan", "pada", "adalah", "ini", "itu"));

    // Pembuat objek awal yang menerima data indeks dari luar
    public Search(InvertedIndexBasic invertedIndex) {
        // Menyimpan data indeks dari luar ke dalam class ini
        this.invertedIndex = invertedIndex;
    }

    // Fungsi pembantu untuk mengubah sebuah kata menjadi kata dasarnya
    private String stem(String kata) {
        // Memecah kata menjadi deretan huruf satu per satu
        char[] chars = kata.toCharArray();
        // Memangkas imbuhan dan menghitung sisa panjang huruf kata dasarnya
        int len = stemmer.stem(chars, chars.length, true);
        // Menggabungkan kembali sisa huruf tersebut menjadi teks kata dasar
        return new String(chars, 0, len);
    }

    // Fungsi pembantu untuk mencari semua nama dokumen yang punya kata dasar yang sama
    private Set<String> cariDokumen(String stemKeyword) {
        // Menyiapkan wadah kosong untuk menampung nama-nama dokumen yang cocok
        Set<String> docs = new LinkedHashSet<>();
        // Mengecek satu per satu setiap kata (t) di dalam daftar indeks
        for (Term t : invertedIndex.getTermList()) {
            // Jika kata dasar yang dicari cocok dengan kata dasar milik term di indeks
            if (stemKeyword.equals(stem(t.getTerm()))) {
                // Mengambil semua dokumen (d) yang memuat kata tersebut
                for (Document d : t.getDocumentList()) {
                    // Memasukkan nama dokumen ke dalam wadah hasil
                    docs.add(d.getDocument());
                }
            }
        }
        // Mengembalikan daftar nama dokumen yang berhasil ditemukan
        return docs;
    }

    // Fungsi utama untuk mencari dokumen yang mengandung SEMUA kata kunci (logika AND)
    public void searchAnd(String query) {
        // Mengecek jika kata kunci pencarian kosong atau hanya berisi spasi
        if (query == null || query.trim().isEmpty()) {
            // Menampilkan pesan peringatan di layar
            System.out.println("Keyword kosong.");
            // Menghentikan proses pencarian
            return;
        }

        // Menyiapkan wadah kosong untuk menampung hasil akhir irisan dokumen
        Set<String> hasil = null;

        // Mengubah kalimat pencarian ke huruf kecil lalu memecahnya per kata (mengabaikan simbol)
        for (String key : query.toLowerCase().split("[^a-z0-9]+")) {
            // Jika potongan kata kosong atau termasuk kata umum (stopword), lewati ke kata berikutnya
            if (key.isEmpty() || stopword.contains(key)) {
                continue;
            }

            // Mengubah kata kunci ke kata dasar lalu mencari dokumen yang memuatnya
            Set<String> docs = cariDokumen(stem(key));

            // Jika satu kata kunci saja tidak ditemukan di dokumen mana pun
            if (docs.isEmpty()) {
                // Menampilkan pesan bahwa tidak ada dokumen yang memuat semua kata kunci
                System.out.println("Tidak ditemukan dokumen yang memuat semua keyword: \"" + query + "\"");
                // Langsung hentikan pencarian karena syarat AND pasti gagal
                return;
            }

            // Jika ini adalah kata kunci pertama yang diproses
            if (hasil == null) {
                // Simpan semua dokumen yang ditemukan sebagai hasil sementara
                hasil = docs;
            } else {
                // Saring hasil sebelumnya agar hanya menyisakan dokumen yang juga ada di pencarian baru (irisan)
                hasil.retainAll(docs);
            }
        }

        // Mengecek jika hasil akhir kosong (tidak ada dokumen yang memuat semua kata kunci)
        if (hasil == null || hasil.isEmpty()) {
            // Menampilkan pesan bahwa tidak ada dokumen yang cocok
            System.out.println("Tidak ada dokumen yang cocok untuk \"" + query + "\".");
        } else {
            // Menampilkan daftar dokumen yang berhasil memuat semua kata kunci
            System.out.println("Dokumen yang memuat semua keyword \"" + query + "\": " + hasil);
        }
    }
}