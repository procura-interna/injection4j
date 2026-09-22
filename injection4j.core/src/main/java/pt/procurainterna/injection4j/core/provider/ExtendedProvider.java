package pt.procurainterna.injection4j.core.provider;

class ExtendedProvider implements ContextualProvider {

  private final Provider provider;
  private final Provider extension;

  ExtendedProvider(final Provider provider, final Provider extension) {
    this.provider = provider;
    this.extension = extension;
  }

  @Override
  public <T> T provide(final Class<T> type) {
    return provide(type, this);
  }

  @Override
  public <T> T provide(final Class<T> type, final Provider dependencySource) {
    try {
      return ContextualProviders.provide(extension, type, new ExtendedProvider(this, dependencySource));

    } catch (final NoStrategyFoundException e) {
      return ContextualProviders.provide(provider, type, new ExtendedProvider(this, dependencySource));
    }
  }

}
