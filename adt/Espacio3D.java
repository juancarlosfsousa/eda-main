package adt;

public interface Espacio3D<E> extends Iterable<E> {
  void insertar(double x, double y, double z, E dato);

  E recuperar(double x, double y, double z);
}