package SourcePackage;

// Membuat cetakan (class) bernama Document yang objeknya bisa dibandingkan/diurutkan
public class Document implements Comparable<Document> {

    // Menyimpan teks/nama dokumen (bisa diakses oleh class ini dan turunannya)
    protected String document;

    // Pembuat objek kosong (tanpa mengisi teks dokumen di awal)
    public Document() {
    }

    // Pembuat objek yang langsung mengisi teks dokumen dari data luar (inDocument)
    public Document(String inDocument) {
        // Memasukkan data teks luar ke dalam penyimpanan milik class ini
        document = inDocument;
    }

    // Fungsi untuk mengambil dan melihat isi teks dokumen
    public String getDocument() {
        // Mengembalikan isi teks dokumen yang tersimpan
        return document;
    }

    // Fungsi untuk membandingkan urutan abjad dokumen ini dengan dokumen lain (o)
    public int compareTo(Document o) {
        // Melakukan perbandingan teks secara otomatis
        return document.compareTo(o.document);
    }

    // Fungsi agar objek langsung menampilkan isi teksnya saat dicetak (print)
    public String toString() {
        // Mengembalikan isi teks dokumen
        return document;
    }

}
