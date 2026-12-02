package SourcePackage;

import java.util.LinkedList;
import org.apache.lucene.analysis.id.IndonesianStemmer;

public class Search {
    private InvertedIndexBasic invertedIndex;
    private IndonesianStemmer stemmer = new IndonesianStemmer();
    private LinkedList<String> stopword = new LinkedList<String>(
            java.util.Arrays.asList("yang", "di", "ke", "dari", "dan", "atau",
                    "untuk", "dengan", "pada", "adalah", "ini", "itu"));

    public Search(InvertedIndexBasic invertedIndex) {
        this.invertedIndex = invertedIndex;
    }

    private String preprocessing(String input) {
        char[] chars = input.toCharArray();
        int len = stemmer.stem(chars, chars.length, true);
        return new String(chars, 0, len);
    }

    public void searchAnd(String query) {
        if (query == null || query.trim().isEmpty()) {
            System.out.println("Keyword kosong.");
            return;
        }

        String[] keywords = query.toLowerCase().split("[^a-z0-9]+");
        LinkedList<String> hasilDokumen = null;

        for (String key : keywords) {
            if (key.isEmpty()) {
                continue;
            }
            if (stopword.contains(key)) {
                continue;
            }

            String preprocessedKey = preprocessing(key);

            // Ambil dokumen dari semua term yang kata dasarnya sama
            LinkedList<String> docsSaatIni = new LinkedList<String>();
            for (Term t : invertedIndex.getTermList()) {
                if (preprocessedKey.equals(preprocessing(t.getTerm()))) {
                    for (Document d : t.getDocumentList()) {
                        String nama = d.getDocument();
                        if (!docsSaatIni.contains(nama)) {
                            docsSaatIni.add(nama);
                        }
                    }
                }
            }

            if (docsSaatIni.isEmpty()) {
                System.out.println("Tidak ditemukan dokumen yang memuat semua keyword: \"" + query + "\"");
                return;
            }

            if (hasilDokumen == null) {
                hasilDokumen = new LinkedList<String>(docsSaatIni);
            } else {
                // Simpan hanya dokumen yang ada di kedua daftar (irisan / AND)
                hasilDokumen.retainAll(docsSaatIni);
            }
        }

        if (hasilDokumen == null || hasilDokumen.isEmpty()) {
            System.out.println("Tidak ada dokumen yang cocok untuk \"" + query + "\".");
        } else {
            System.out.println("Dokumen yang memuat semua keyword \"" + query + "\": " + hasilDokumen);
        }
    }
}