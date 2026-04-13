package adt;

public interface DictionaryRepeatedKeys<K, V> extends Iterable<K> {
  void put(K key, V value);

  List<V> get(K key);

  void delete(K key);

  int size();

  boolean isEmpty();
}