package SourcePackage;

import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;
import org.apache.lucene.analysis.id.IndonesianAnalyzer;
import java.utill.LinkedList;
import java.io.StringReader;
public class IndonesiaSS {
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
}
