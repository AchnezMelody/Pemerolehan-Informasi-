package SourcePackage;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListOrderedUnique<E> extends LinkedList<E> {

    // Sisipkan e secara terurut. Jika elemen yang sama sudah ada, e tidak ditambahkan.
    public boolean addSort(E e) {
        ListIterator<E> iterator = this.listIterator();
        while (iterator.hasNext()) {
            int hasil = compare(iterator.next(), e);

            if (hasil > 0) {
                // Elemen ini lebih besar dari e: sisipkan e tepat sebelumnya
                iterator.previous();
                iterator.add(e);
                return true;
            }
            if (hasil == 0) {
                // Sudah ada (duplikat), tidak perlu ditambahkan lagi
                return true;
            }
        }
        // e paling besar: taruh di akhir list
        iterator.add(e);
        return true;
    }

  // Fungsi untuk mencari data di dalam daftar yang sama persis dengan data yang dicari (e)
    public E get(E e) {
        for (E item : this) {
            if (compare(item, e) == 0) {
                return item;
            }
        }
        return null;
    }

    @Override
    // Fungsi agar seluruh isi daftar bisa diubah menjadi teks rapi saat dicetak
    public String toString() {
        // Menyiapkan alat bantu untuk menggabungkan banyak teks agar lebih ringan
        StringBuilder sb = new StringBuilder();
        // Mengecek satu per satu setiap data (item) yang ada di dalam daftar
        for (E item : this) {
            // Menempelkan teks data tersebut lalu memberinya spasi
            sb.append(item).append(" ");
        }
        // Mengembalikan seluruh teks yang sudah digabungkan
        return sb.toString();
    }

    // Membungkam peringatan teknis dari Java terkait pengecekan tipe data
    @SuppressWarnings({"unchecked", "rawtypes"})
    // Fungsi pembantu khusus di dalam class ini untuk membandingkan dua data (a dan b)
    private int compare(E a, E b) {
        // Memaksa kedua data dibandingkan menggunakan aturan compareTo milik masing-masing
        return ((Comparable) a).compareTo(b);
    }
}