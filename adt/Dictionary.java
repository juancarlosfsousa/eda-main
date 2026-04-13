package adt;

public interface Dictionary<K, V> extends Iterable<K> {
  void put(K key, V value);

  V get(K key);

  void delete(K key);

  int size();

  boolean isEmpty();
}