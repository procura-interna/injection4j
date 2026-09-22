package pt.procurainterna.injection4j.core.provider;

public interface Provider {

  <T> T provide(Class<T> type);

  /**
   * Returns a provider that prefers {@code extension}, falling back to this provider.
   */
  default Provider extendedBy(final Provider extension) {
    return Providers.extend(this, extension);
  }

}
