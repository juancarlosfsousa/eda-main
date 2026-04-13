package ds;

public class HashTableNullKey<K, V> {
  private Entry<K, V>[] buckets;
  private int size;
  private V nullValue;
  private boolean hasNullKey;
  private static final int CAPACITY = 11;

  @SuppressWarnings("unchecked")
  public HashTableNullKey() {
    buckets = new Entry[CAPACITY];
    size = 0;
    hasNullKey = false;
  }

  private int hash(K key) {
    if (key == null)
      return -1;
    return Math.abs(key.hashCode()) % buckets.length;
  }

  public void put(K key, V value) {
    if (key == null) {
      nullValue = value;
      if (!hasNullKey) {
        hasNullKey = true;
        size++;
      }
      return;
    }
    int index = hash(key);
    buckets[index] = new Entry<>(key, value);
    size++;
  }

  public V get(K key) {
    if (key == null)
      return hasNullKey ? nullValue : null;
    int index = hash(key);
    return (buckets[index] != null && buckets[index].key.equals(key)) ? buckets[index].value : null;
  }

  private static class Entry<K, V> {
    K key;
    V value;

    Entry(K k, V v) {
      key = k;
      value = v;
    }
  }
}