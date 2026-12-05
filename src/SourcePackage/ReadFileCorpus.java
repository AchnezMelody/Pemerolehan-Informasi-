package SourcePackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.StringTokenizer;

public class ReadFileCorpus {

    // '-' dan '/' diganti spasi sebelum tokenisasi
    private static final String REGEX_PEMISAH = "[-/]";

    // Tanda baca yang dibuang dari token
    private static final String REGEX_TANDA_BACA = "[!\"&'()*,.:@]";

    private final String folderPath;

    public ReadFileCorpus(String folderPath) {
        this.folderPath = folderPath;
    }

    // Baca semua file di folder korpus dan bangun inverted index-nya
    public InvertedIndexBasic loadIndex() {
        InvertedIndexBasic index = new InvertedIndexBasic();
        File dir = new File(folderPath);

        if (!dir.isDirectory()) {
            System.out.println("Direktori " + folderPath + " tidak ditemukan.");
            return index;
        }

        // Hanya file, folder dilewati
        File[] files = dir.listFiles(File::isFile);
        if (files == null) {
            System.err.println("Gagal membaca isi direktori.");
            return index;
        }

        // Urutkan berdasarkan nama agar hasil konsisten
        Arrays.sort(files, Comparator.comparing(File::getName));

        for (File file : files) {
            // docId = nama file tanpa ekstensi
            String docId = file.getName().replaceFirst("\\.[^.]+$", "");
            processFile(file, docId, index);
        }
        return index;
    }

    // membantu untuk membaca isi satu file baris demi baris dan memecahnya jadi kata
    private void processFile(File file, String docId, InvertedIndexBasic index) {
        // Membuka file untuk dibaca isinya dan otomatis menutupnya setelah selesai
        try (Scanner input = new Scanner(file)) {
            // Terus mengulang selama masih ada baris teks berikutnya di dalam file
            while (input.hasNextLine()) {
                // Membaca satu baris, mengubahnya ke huruf kecil semua, lalu mengganti '-' dan '/' dengan spasi
                String line = input.nextLine().toLowerCase().replaceAll(REGEX_PEMISAH, " ");
                // Memecah baris kalimat tersebut menjadi potongan kata per kata berdasarkan spasi
                StringTokenizer tokens = new StringTokenizer(line);


                // Terus mengulang selama masih ada potongan kata berikutnya
                while (tokens.hasMoreTokens()) {
                    String token = tokens.nextToken().replaceAll(REGEX_TANDA_BACA, "");

                    // Token yang isinya hanya tanda baca jadi kosong, jangan diindeks
                    if (!token.isEmpty()) {
                        index.add(token, docId);
                    }
                }
            }
         // Menangkap error jika file tiba-tiba tidak ditemukan saat akan dibaca
        } catch (FileNotFoundException e) {
            System.err.println("File tidak ditemukan: " + file.getName());
        }
    }
}