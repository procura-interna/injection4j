package pt.procurainterna.injection4j.core.provider;

public interface Provider {

  <T> T provide(Class<T> type);

  <T> T provide(Class<T> type, Provider dependencySource);

}
