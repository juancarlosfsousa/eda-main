package ds;

import adt.Espacio3D;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

public class Espacio3DImpl<E> implements Espacio3D<E> {
  private HashMap<Point3D, E> storage;

  public Espacio3DImpl() {
    storage = new HashMap<>();
  }

  @Override
  public void insertar(double x, double y, double z, E dato) {
    storage.put(new Point3D(x, y, z), dato);
  }

  @Override
  public E recuperar(double x, double y, double z) {
    return storage.get(new Point3D(x, y, z));
  }

  @Override
  public String toString() {
    return storage.toString();
  }

  @Override
  public Iterator<E> iterator() {
    return storage.values().iterator();
  }

  private static class Point3D {
    double x, y, z;

    Point3D(double x, double y, double z) {
      this.x = x;
      this.y = y;
      this.z = z;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o)
        return true;
      if (!(o instanceof Point3D))
        return false;
      Point3D point3D = (Point3D) o;
      return Double.compare(point3D.x, x) == 0 && Double.compare(point3D.y, y) == 0
          && Double.compare(point3D.z, z) == 0;
    }

    @Override
    public int hashCode() {
      return Objects.hash(x, y, z);
    }
  }
}