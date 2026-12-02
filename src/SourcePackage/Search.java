package SourcePackage;

import java.util.LinkedList;

public class Search {
    private InvertedIndexBasic invertedIndex;

    public Search(InvertedIndexBasic invertedIndex) {
        this.invertedIndex = invertedIndex;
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

            Term found = invertedIndex.getTermList().get(new Term(key));
            if (found == null) {
                System.out.println("Tidak ada dokumen yang memuat semua keyword: \"" + query + "\"");
                return;
            }

            // Ambil daftar nama dokumen untuk term saat ini
//            LinkedList<String> docsSaatIni = new LinkedList<>();
            LinkedList<String> docsSaatIni = new LinkedList<String>();
            for (Document d : found.getDocumentList()) {
                docsSaatIni.add(d.getDocument());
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
