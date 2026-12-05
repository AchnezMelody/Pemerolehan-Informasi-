package SourcePackage;

import java.util.LinkedList;
import java.util.ListIterator;

// Linked list yang selalu terurut dan tidak menerima elemen yang sama (unik)
public class LinkedListOrderedUnique<E> extends LinkedList<E> {

    // Sisipkan e secara terurut. Jika elemen yang sama sudah ada, e tidak ditambahkan.
    public boolean addSort(E e) {
        // Membuat iterator dua arah yang mulai dari awal list
        ListIterator<E> iterator = this.listIterator();
        // Menelusuri list dari depan ke belakang
        while (iterator.hasNext()) {
            // Mengambil elemen berikutnya dan menyimpannya di temp
            E temp = iterator.next();
            // Jika temp sama dengan e (compareTo bernilai 0), berarti e duplikat
            if ((((Comparable) temp).compareTo(e)) == 0) {
                // Tidak perlu ditambahkan lagi
                return true;
            }
            // Jika temp lebih besar dari e (compareTo bernilai positif), posisi e tepat sebelum temp
            if ((((Comparable) temp).compareTo(e)) > 0) {
                // Mundur satu langkah supaya kursor berada sebelum temp
                iterator.previous();
                // Menyisipkan e di posisi tersebut
                iterator.add(e);
                return true;
            }
            // Jika temp lebih kecil dari e, tidak ada tindakan dan loop lanjut ke elemen berikutnya
        }
        // Loop selesai tanpa return: e paling besar (atau list masih kosong), taruh di akhir
        iterator.add(e);
        return true;
    }

    // Mencari elemen di dalam list yang sama dengan e, dan mengembalikan elemen aslinya
    public E get(E e) {
        // Membuat iterator yang mulai dari awal list
        ListIterator<E> iterator = this.listIterator();
        // Menelusuri list dari depan ke belakang
        while (iterator.hasNext()) {
            // Mengambil elemen berikutnya dan menyimpannya di temp
            E temp = iterator.next();
            // Jika temp sama dengan e (compareTo bernilai 0), elemen sudah ditemukan
            if (((Comparable) temp).compareTo(e) == 0) {
                // Mengembalikan elemen yang ada di dalam list
                return temp;
            }
        }
        // Tidak ada elemen yang sama, mengembalikan null
        return null;
    }

    // Mengubah seluruh isi list menjadi satu teks, tiap elemen dipisah spasi
    public String toString() {
        // Menyiapkan teks kosong untuk menampung hasil
        String temp = "";
        // Membuat iterator yang mulai dari awal list
        ListIterator<E> iterator = this.listIterator();
        // Menelusuri list dari depan ke belakang
        while (iterator.hasNext()) {
            // Menempelkan elemen (lewat toString miliknya) lalu diberi spasi
            temp = temp + iterator.next() + " ";
        }
        // Mengembalikan teks gabungan
        return temp;
    }
}