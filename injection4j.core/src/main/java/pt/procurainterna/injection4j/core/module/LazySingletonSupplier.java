package pt.procurainterna.injection4j.core.module;

import java.util.function.Supplier;

class LazySingletonSupplier<T> implements Supplier<T> {

  private final Object lock = new Object();

  private T value = null;
  private volatile boolean notSet = true;

  private Supplier<? extends T> supplier;

  public LazySingletonSupplier(final Supplier<? extends T> supplier) {
    this.supplier = supplier;
  }

  @Override
  public T get() {
    if (notSet) {
      synchronized (lock) {
        if (notSet) {
          final T val = supplier.get();
          value = val;
          supplier = null;
          notSet = false;
          return val;
        }
      }
    }

    return value;
  }
}
