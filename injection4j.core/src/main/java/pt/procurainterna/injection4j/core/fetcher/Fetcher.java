package pt.procurainterna.injection4j.core.fetcher;

public interface Fetcher {

  <T> T fetch(Class<T> type);

}
