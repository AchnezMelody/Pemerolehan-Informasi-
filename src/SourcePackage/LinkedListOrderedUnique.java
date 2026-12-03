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

    // Cari elemen yang sama dengan e (berdasarkan compareTo), null jika tidak ada
    public E get(E e) {
        for (E item : this) {
            if (compare(item, e) == 0) {
                return item;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (E item : this) {
            sb.append(item).append(" ");
        }
        return sb.toString();
    }

    // Elemen harus mengimplementasikan Comparable (misalnya Term dan Document)
    @SuppressWarnings({"unchecked", "rawtypes"})
    private int compare(E a, E b) {
        return ((Comparable) a).compareTo(b);
    }
}