package ru.mirea.task27;

import java.util.ArrayList;
import java.util.List;

public final class hashtab<V> {
    private static final int CAPACITY = 16;
    private final List<List<Entry<V>>> buckets = new ArrayList<>(CAPACITY);

    private record Entry<V>(String key, V value) {
    }

    public hashtab() {
        hashtabInit();
    }

    public void hashtabInit() {
        buckets.clear();
        for (int i = 0; i < CAPACITY; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    public int hashtabHash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = 31 * hash + key.charAt(i);
        }
        return Math.floorMod(hash, CAPACITY);
    }

    public void hashtabAdd(String key, V value) {
        List<Entry<V>> bucket = buckets.get(hashtabHash(key));
        Entry<V> entry = new Entry<>(key, value);
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key().equals(key)) {
                bucket.set(i, entry);
                return;
            }
        }
        bucket.add(entry);
    }

    public V hashtabLookup(String key) {
        for (Entry<V> entry : buckets.get(hashtabHash(key))) {
            if (entry.key().equals(key)) {
                return entry.value();
            }
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        return buckets.get(hashtabHash(key)).removeIf(entry -> entry.key().equals(key));
    }
}
