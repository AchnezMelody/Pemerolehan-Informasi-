package SourcePackage;

import java.util.LinkedList;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;
import org.apache.lucene.analysis.id.IndonesianAnalyzer;
import java.io.StringReader;

public class Search {
    private InvertedIndexBasic invertedIndex;

    public LinkedList<String> proses(String text){
            LinkedList<String> hasil = new LinkedList<>();
            IndonesianAnalyzer analyzer = new IndonesianAnalyzer();
            TokenStream tokenStream = analyzer.tokenStream("content", new StringReader(text));
            CharTermAttribute charTermAttribute = tokenStream.addAttribute(CharTermAttribute.class);
            tokenStream.reset();
            while (tokenStream.incrementToken()) {
                String token = charTermAttribute.toString();
                hasil.add(token);
            }
            tokenStream.end();
            tokenStream.close();
            analyzer.close();

            return hasil;
        }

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
