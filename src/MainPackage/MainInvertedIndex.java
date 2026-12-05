package MainPackage;

import java.util.Scanner;

import SourcePackage.InvertedIndexBasic;
import SourcePackage.ReadFileCorpus;
import SourcePackage.Search;

public class MainInvertedIndex {

    public static void main(String[] args) {
        String path = "Koleksi";

        // 1. Bangun index dari folder
        ReadFileCorpus reader = new ReadFileCorpus(path);
        InvertedIndexBasic cobaList = reader.loadIndex();

        // 2. Cetak hasil inverted index
        // System.out.println(cobaList);

        // 3. Siapkan pencarian (index diserahkan ke Search)
        Search search = new Search(cobaList);

        // 4. Cari berdasarkan input keyboard
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan keyword: ");
        String query = sc.nextLine();

        search.searchAnd(query);
    }
}