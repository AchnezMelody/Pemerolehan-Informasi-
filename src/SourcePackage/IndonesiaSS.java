package SourcePackage;

import java.io.IOException;
import java.io.StringReader;
import java.util.LinkedList;

import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.id.IndonesianAnalyzer;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;

public class IndonesiaSS {

    public LinkedList<String> proses(String text) {
        LinkedList<String> hasil = new LinkedList<String>();
        IndonesianAnalyzer analyzer = new IndonesianAnalyzer();

        try (TokenStream tokenStream = analyzer.tokenStream("content", new StringReader(text))) {
            CharTermAttribute attr = tokenStream.addAttribute(CharTermAttribute.class);
            tokenStream.reset();
            while (tokenStream.incrementToken()) {
                hasil.add(attr.toString());
            }
            tokenStream.end();
        } catch (IOException e) {
            System.err.println("Gagal memproses teks: " + text);
        }

        analyzer.close();
        return hasil;
    }
}