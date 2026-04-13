package ds;

import adt.DictionaryRepeatedKeys;
import adt.List;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashTableRepeatedKeys<K, V> implements DictionaryRepeatedKeys<K, V> {
  private List<Entry<K, V>>[] buckets;
  private int size;
  private static final int CAPACITY = 11;

  @SuppressWarnings("unchecked")
  public HashTableRepeatedKeys() {
    buckets = new List[CAPACITY];
    for (int i = 0; i < CAPACITY; i++) {
      buckets[i] = new ListImpl<>();
    }
    size = 0;
  }

  private int hash(K key) {
    return Math.abs(key.hashCode()) % buckets.length;
  }

  @Override
  public void put(K key, V value) {
    int index = hash(key);
    buckets[index].insert(0, new Entry<>(key, value));
    size++;
  }

  @Override
  public List<V> get(K key) {
    int index = hash(key);
    List<V> results = new ListImpl<>();
    try {
      for (Entry<K, V> entry : buckets[index]) {
        if (entry.key.equals(key)) {
          results.insert(results.size(), entry.value);
        }
      }
    } catch (Exception e) {
    }
    return results;
  }

  @Override
  public void delete(K key) {
    int index = hash(key);
    try {
      for (int i = 0; i < buckets[index].size(); i++) {
        if (buckets[index].get(i).key.equals(key)) {
          buckets[index].delete(i);
          i--;
          size--;
        }
      }
    } catch (Exception e) {
    }
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  @Override
  public Iterator<K> iterator() {
    return new Iterator<K>() {
      int b = 0;
      Iterator<Entry<K, V>> it = buckets[0].iterator();

      @Override
      public boolean hasNext() {
        while (b < buckets.length) {
          if (it.hasNext())
            return true;
          b++;
          if (b < buckets.length)
            it = buckets[b].iterator();
        }
        return false;
      }

      @Override
      public K next() {
        if (!hasNext())
          throw new NoSuchElementException();
        return it.next().key;
      }
    };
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