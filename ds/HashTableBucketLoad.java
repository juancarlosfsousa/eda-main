package ds;

public class HashTableBucketLoad<K, V> {
  private int[] bucketCounts;
  private int size;
  private static final int CAPACITY = 11;

  public HashTableBucketLoad() {
    bucketCounts = new int[CAPACITY];
    size = 0;
  }

  public void put(K key, V value) {
    int index = Math.abs(key.hashCode()) % bucketCounts.length;
    bucketCounts[index]++;
    size++;
  }

  public int getBucketLoad(int index) {
    if (index < 0 || index >= bucketCounts.length)
      return 0;
    return bucketCounts[index];
  }
}