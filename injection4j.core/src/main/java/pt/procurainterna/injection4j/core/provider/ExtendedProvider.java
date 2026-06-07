package pt.procurainterna.injection4j.core.provider;

public class ExtendedProvider implements Provider {

  private final Provider provider;
  private final Provider extension;

  public ExtendedProvider(final Provider provider, final Provider extension) {
    this.provider = provider;
    this.extension = extension;
  }

  @Override
  public <T> T provide(final Class<T> type) {
    try {
      return extension.provide(type, this);

    } catch (final NoStrategyFoundException e) {
      return provider.provide(type, this);
    }
  }

  @Override
  public <T> T provide(final Class<T> type, final Provider dependencySource) {
    try {
      return extension.provide(type, new ExtendedProvider(this, dependencySource));

    } catch (final NoStrategyFoundException e) {
      return provider.provide(type, new ExtendedProvider(this, dependencySource));
    }
  }

}
