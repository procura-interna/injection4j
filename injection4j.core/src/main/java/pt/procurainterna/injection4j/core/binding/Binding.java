package pt.procurainterna.injection4j.core.binding;

import pt.procurainterna.injection4j.core.strategy.Strategy;

public class Binding<T> {

  public final Class<T> type;
  public final Strategy<? extends T> strategy;

  public Binding(final Class<T> type, final Strategy<? extends T> strategy) {
    this.type = type;
    this.strategy = strategy;
  }


}
