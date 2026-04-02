package pt.procurainterna.injection4j.core.strategy;

import pt.procurainterna.injection4j.core.fetcher.Fetcher;

public interface Strategy<T> {

  T execute(Fetcher fetcher);

}
