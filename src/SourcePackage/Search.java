package SourcePackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.lucene.analysis.id.IndonesianStemmer;

public class Search {

    private final InvertedIndexBasic invertedIndex;
    private final IndonesianStemmer stemmer = new IndonesianStemmer();

    // HashSet agar pengecekan stopword cepat
    private final Set<String> stopword = new HashSet<>(Arrays.asList(
            "yang", "di", "ke", "dari", "dan", "atau",
            "untuk", "dengan", "pada", "adalah", "ini", "itu"));

    public Search(InvertedIndexBasic invertedIndex) {
        this.invertedIndex = invertedIndex;
    }

    // Ubah kata menjadi kata dasar (stemming Lucene)
    private String stem(String kata) {
        char[] chars = kata.toCharArray();
        int len = stemmer.stem(chars, chars.length, true);
        return new String(chars, 0, len);
    }

    // Kumpulkan dokumen dari semua term yang kata dasarnya sama dengan stemKeyword
    private Set<String> cariDokumen(String stemKeyword) {
        Set<String> docs = new LinkedHashSet<>();
        for (Term t : invertedIndex.getTermList()) {
            if (stemKeyword.equals(stem(t.getTerm()))) {
                for (Document d : t.getDocumentList()) {
                    docs.add(d.getDocument());
                }
            }
        }
        return docs;
    }

    // Cari dokumen yang memuat SEMUA keyword (irisan hasil tiap keyword)
    public void searchAnd(String query) {
        if (query == null || query.trim().isEmpty()) {
            System.out.println("Keyword kosong.");
            return;
        }

        Set<String> hasil = null;

        for (String key : query.toLowerCase().split("[^a-z0-9]+")) {
            // Stopword dicek sebelum stemming
            if (key.isEmpty() || stopword.contains(key)) {
                continue;
            }

            Set<String> docs = cariDokumen(stem(key));

            // Satu keyword saja tidak ketemu, hasil AND pasti kosong
            if (docs.isEmpty()) {
                System.out.println("Tidak ditemukan dokumen yang memuat semua keyword: \"" + query + "\"");
                return;
            }

            if (hasil == null) {
                hasil = docs;
            } else {
                hasil.retainAll(docs); // sisakan dokumen yang ada di kedua himpunan
            }
        }

        if (hasil == null || hasil.isEmpty()) {
            System.out.println("Tidak ada dokumen yang cocok untuk \"" + query + "\".");
        } else {
            System.out.println("Dokumen yang memuat semua keyword \"" + query + "\": " + hasil);
        }
    }
}