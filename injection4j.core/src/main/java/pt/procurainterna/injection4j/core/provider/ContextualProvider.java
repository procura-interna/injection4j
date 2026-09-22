package pt.procurainterna.injection4j.core.provider;

/**
 * Package-private SPI for composite resolution: resolve {@code type} while routing dependency
 * lookups through {@code dependencySource}. Not part of the public {@link Provider} API.
 */
interface ContextualProvider extends Provider {

  <T> T provide(Class<T> type, Provider dependencySource);

}
