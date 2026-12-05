package MainPackage;

import java.util.Scanner;

import SourcePackage.InvertedIndexBasic;
import SourcePackage.ReadFileCorpus;
import SourcePackage.Search;

public class MainInvertedIndex {

    public static void main(String[] args) {
        String path = "Koleksi";

        // 1. Bangun index 
        ReadFileCorpus reader = new ReadFileCorpus(path);
        InvertedIndexBasic cobaList = reader.loadIndex();

<<<<<<< HEAD
        // 2. Cetak hasil inverted index
        // System.out.println(cobaList);

        // 3. Siapkan pencarian (index diserahkan ke Search)
=======
        // 2. Proses pencarian 
>>>>>>> 0d90b0145b5c5f6e1d454b7b08011cdeed582a73
        Search search = new Search(cobaList);
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan keyword: ");
        String query = sc.nextLine();
        search.searchAnd(query);
    }
}