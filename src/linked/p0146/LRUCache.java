package linked.p0146;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 146. LRU 缓存 */
public class LRUCache {
    private final Map<Integer, Entry> entries = new HashMap<>();
    private final Entry head = new Entry(0, 0);
    private final Entry tail = new Entry(0, 0);
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public int get(int key) {
        Entry entry = entries.get(key);
        if (entry == null) {
            return -1;
        }
        unlink(entry);
        addFirst(entry);
        return entry.value;
    }

    public void put(int key, int value) {
        Entry entry = entries.get(key);
        if (entry != null) {
            entry.value = value;
            unlink(entry);
        } else {
            entry = new Entry(key, value);
            entries.put(key, entry);
        }
        addFirst(entry);
        if (entries.size() > capacity) {
            Entry oldest = tail.previous;
            unlink(oldest);
            entries.remove(oldest.key);
        }
    }

    private void unlink(Entry entry) {
        entry.previous.next = entry.next;
        entry.next.previous = entry.previous;
    }

    private void addFirst(Entry entry) {
        entry.previous = head;
        entry.next = head.next;
        head.next.previous = entry;
        head.next = entry;
    }

    private static class Entry {
        final int key;
        int value;
        Entry previous;
        Entry next;

        Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        int first = cache.get(1);
        cache.put(3, 3);
        System.out.println(List.of(first, cache.get(2), cache.get(3)));
    }
}
