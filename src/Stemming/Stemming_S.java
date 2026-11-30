
package Stemming;

import java.io.StringReader;

import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;
import org.apache.lucene.analysis.id.IndonesianStemmer;
import org.apache.lucene.analysis.id.IndonesianAnalyzer;

public class Stemming_S {
    public static void main(String[] args) throws Exception {

        // Membuat objek stemmer
        IndonesianStemmer stemmer = new IndonesianStemmer();

        // Membuat objek analyzer
        IndonesianAnalyzer analyzer = new IndonesianAnalyzer();

        // Proses stemming
        String term = "mengatur";
        char[] chars = term.toCharArray();

        int len = stemmer.stem(chars, chars.length, true);
        String stem = new String(chars, 0, len);

        System.out.println("Hasil stemming: " + stem);

        // Proses stopword removal dan stemming
        String stopwordTerm = "yang diatur";

        TokenStream tokenStream =
            analyzer.tokenStream("content", new StringReader(stopwordTerm));

        CharTermAttribute attribute =
            tokenStream.addAttribute(CharTermAttribute.class);

        tokenStream.reset();

        System.out.print("Hasil analyzer: ");

        while (tokenStream.incrementToken()) {
            System.out.print(attribute.toString() + " ");
        }

        tokenStream.end();
        tokenStream.close();
        analyzer.close();
    }
}
