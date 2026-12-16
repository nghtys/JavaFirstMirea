package ru.mirea.task28;

import java.util.ArrayList;
import java.util.List;

public final class DoubleHashTable<V> {
    private record Entry<V>(double key, V value) {
    }

    private final List<List<Entry<V>>> buckets = new ArrayList<>();

    public DoubleHashTable() {
        this(17);
    }

    public DoubleHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер таблицы должен быть положительным");
        }
        for (int i = 0; i < capacity; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    private List<Entry<V>> bucket(double key) {
        long bits = Double.doubleToLongBits(key);
        int hash = (int) (bits ^ (bits >>> 32));
        return buckets.get(Math.floorMod(hash, buckets.size()));
    }

    public void put(double key, V value) {
        List<Entry<V>> entries = bucket(key);
        for (int i = 0; i < entries.size(); i++) {
            if (Double.compare(entries.get(i).key(), key) == 0) {
                entries.set(i, new Entry<>(key, value));
                return;
            }
        }
        entries.add(new Entry<>(key, value));
    }

    public V get(double key) {
        for (Entry<V> entry : bucket(key)) {
            if (Double.compare(entry.key(), key) == 0) {
                return entry.value();
            }
        }
        return null;
    }

    public boolean remove(double key) {
        return bucket(key).removeIf(entry -> Double.compare(entry.key(), key) == 0);
    }
}
