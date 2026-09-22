package pt.procurainterna.injection4j.core.provider;

/** Package-private helpers for {@link ContextualProvider}. */
final class ContextualProviders {

  private ContextualProviders() {}

  static <T> T provide(
      final Provider provider, final Class<T> type, final Provider dependencySource) {
    if (provider instanceof ContextualProvider) {
      return ((ContextualProvider) provider).provide(type, dependencySource);
    }
    return provider.provide(type);
  }
}
