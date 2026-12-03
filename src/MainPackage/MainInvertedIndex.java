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

        // 2. Proses pencarian 
        Search search = new Search(cobaList);
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan keyword: ");
        String query = sc.nextLine();
        search.searchAnd(query);
    }
}