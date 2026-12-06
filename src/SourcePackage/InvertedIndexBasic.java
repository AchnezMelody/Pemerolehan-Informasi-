package SourcePackage;

// Membuat cetakan (class) untuk menyusun daftar indeks kata dan dokumennya
public class InvertedIndexBasic {

    // Menyimpan daftar kata (Term) yang otomatis terurut dan tidak boleh kembar
    protected LinkedListOrderedUnique<Term> termList;

    // Pembuat objek awal yang langsung menyiapkan wadah daftar kata kosong
    public InvertedIndexBasic() {
        // Membuat wadah daftar kata baru
        termList = new LinkedListOrderedUnique<>();
    }

    // Fungsi untuk mengambil dan melihat seluruh isi daftar kata
    public LinkedListOrderedUnique<Term> getTermList() {
        // Mengembalikan daftar kata yang tersimpan
        return termList;
    }

    // Fungsi untuk memasukkan pasangan kata (pTerm) dan asal dokumennya (pDocument)
    public void add(String pTerm, String pDocument) {
        // Mencari apakah kata tersebut sudah ada di dalam daftar sebelumnya
        Term term = termList.get(new Term(pTerm));

        // Jika kata belum ada di daftar (hasil pencarian kosong/null)
        if (term == null) {
            // Membuat data kata baru
            term = new Term(pTerm);
            // Memasukkan kata baru ke daftar sekaligus mengurutkannya sesuai abjad
            termList.addSort(term);
        }

        // Mencatat nama dokumen ke dalam data kata tersebut (baik kata baru maupun lama)
        term.addDocument(pDocument);
    }

    // Menandakan fungsi bawaan Java di bawah ini ditulis ulang sesuai kebutuhan
    // Fungsi agar seluruh isi daftar kata bisa diubah menjadi teks rapi saat dicetak
    @Override
    public String toString() {
        // Menyiapkan alat bantu untuk menggabungkan banyak teks agar lebih ringan
        StringBuilder sb = new StringBuilder();
        // Mengulang/mengecek satu per satu setiap kata (t) yang ada di dalam daftar (LinkedList sudah Iterable)
        for (Term t : termList) {
            // Memanggil toString() milik Term, lalu menambahkan baris baru (enter)
            sb.append(t.toString()).append("\n");
        }
        // Mengembalikan seluruh teks yang sudah digabungkan
        return sb.toString();
    }
}