package pt.procurainterna.injection4j.core.module;

import pt.procurainterna.injection4j.core.fetcher.Fetcher;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public class LazySingletonStrategy<T> implements Strategy<T> {

  private final Object lock = new Object();

  private T value = null;
  private volatile boolean notSet = true;

  private Strategy<? extends T> strategy;

  public LazySingletonStrategy(final Strategy<? extends T> strategy) {
    this.strategy = strategy;
  }

  @Override
  public T execute(Fetcher fetcher) {
    if (notSet) {
      synchronized (lock) {
        if (notSet) {
          final T val = strategy.execute(fetcher);
          value = val;
          strategy = null;
          notSet = false;
          return val;
        }
      }
    }

    return value;
  }
}
