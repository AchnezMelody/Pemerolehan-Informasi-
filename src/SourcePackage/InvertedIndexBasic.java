package SourcePackage;

public class InvertedIndexBasic {

    protected LinkedListOrderedUnique<Term> termList;

    public InvertedIndexBasic() {
        termList = new LinkedListOrderedUnique<>();
    }

    public LinkedListOrderedUnique<Term> getTermList() {
        return termList;
    }

    // Tambahkan pasangan (term, dokumen) ke inverted index
    public void add(String pTerm, String pDocument) {
        Term term = termList.get(new Term(pTerm));

        // Term belum ada: buat baru dan sisipkan ke termList secara terurut
        if (term == null) {
            term = new Term(pTerm);
            termList.addSort(term);
        }

        // Term baru maupun lama sama-sama dicatat dokumennya
        term.addDocument(pDocument);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Term t : termList) {
            sb.append(t).append("\n");
        }
        return sb.toString();
    }
}