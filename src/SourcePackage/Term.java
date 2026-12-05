package SourcePackage;

// kelas ini berfungsi unk cetak biru pada data "kata" yg boleh di bandingkan
public class Term implements Comparable<Term> { 

    // tempat menyimpan tulisan (misalkan : "kucing") agar tertutup dari luar.
    protected String term;

    // dari daftar dokumen yg memuat kata, dan otomatis terurut dab tidak ganda
    protected LinkedListOrderedUnique<Document> documentList;

    // tahap awal saat bikin kartu kata baru. simpan dan siapkan daftar dokumen kosong. 
    public Term(String inTerm) {

        // masukan kata yg diberikan ketempat term
        term = inTerm;
        // Buat document list
        documentList = new LinkedListOrderedUnique<Document>();

    }

    // perintah menambahkan nama dokumen ke daftar
    public void addDocument(String doc) {

        // cara mengecek apakah dokumen ini sudah tercatat atau belum
        Document existingDoc = documentList.get(new Document(doc));

        // jika belum ada
        if (existingDoc == null) {

            // maka akan memasukan dokumennya dan langsung di urutkan.
            documentList.addSort(new Document(doc));
        }
    }

    // bagian ini berfungsi untuk melihat "mengintip" untuk mengambil isi kata
    public String getTerm() {
        return term;
    }

    // melihat untuk mengambil daftar dukumennya
    public LinkedListOrderedUnique<Document> getDocumentList() {
        return documentList;
    }

    // membandingkan urutan dua kata "misalnya A sebelum B"
    public int compareTo(Term o) {

        // membandingkan huruf katanya sesuai urutan standar
        return term.compareTo(o.term);
    }

    // Aturan mengubah isi objek ini jadi tulisan yang enak dibaca.
    @Override
    public String toString() {

        // Mulai buat teks: tulis katanya lalu beri tanda panah =>.
        String temp = term + " => ";

        // Sambungkan dengan daftar nama dokumennya.
        temp = temp + documentList.toString();

        // Keluarkan hasil teks jadinya.
        return temp;
    }

}
