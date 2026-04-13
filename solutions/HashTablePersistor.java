package solutions;

import java.io.*;
import java.util.HashMap;

public class HashTablePersistor {

  public static <K, V> void saveToFile(HashMap<K, V> table, String filename) {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
      oos.writeObject(table);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @SuppressWarnings("unchecked")
  public static <K, V> HashMap<K, V> loadFromFile(String filename) {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
      return (HashMap<K, V>) ois.readObject();
    } catch (IOException | ClassNotFoundException e) {
      e.printStackTrace();
      return null;
    }
  }
}