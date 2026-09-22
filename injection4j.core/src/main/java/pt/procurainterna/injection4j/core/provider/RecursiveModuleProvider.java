package pt.procurainterna.injection4j.core.provider;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.fetcher.Fetcher;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class RecursiveModuleProvider implements ContextualProvider {

  private final Module module;

  RecursiveModuleProvider(final Module module) {
    this.module = module;
  }

  @Override
  public <T> T provide(final Class<T> type) {
    return provide(type, this);
  }

  /**
   * Resolves {@code type} using this provider's module, but routes dependency lookups through
   * {@code dependencySource} so an outer composite (via {@link Providers#extend}) can supply a
   * wider binding view without exposing that on {@link Provider}.
   */
  @Override
  public <T> T provide(final Class<T> type, final Provider dependencySource) {
    final Optional<Binding<T>> searchResult = module.bindingFor(type);

    if (searchResult.isEmpty()) {
      if (Provider.class.equals(type)) {
        return (T) this;
      }

      throw new NoStrategyFoundException(type);
    }

    final Strategy<? extends T> strategy = searchResult.get().strategy;

    return strategy.execute(new DelegatingFetcher<>(type, dependencySource));
  }

  private class DelegatingFetcher<T> implements Fetcher {

    private final Class<T> type;
    private final Provider dependencySource;

    private DelegatingFetcher(final Class<T> type, final Provider dependencySource) {
      this.type = type;
      this.dependencySource = dependencySource;
    }

    @Override
    public <D> D fetch(final Class<D> dependencyType) {
      try {
        return dependencySource.provide(dependencyType);

      } catch (final NoStrategyFoundException e) {
        if (RecursiveModuleProvider.this == dependencySource) {
          throw new UnresolvedDependencyException(type, dependencyType, e);
        }

        try {
          return RecursiveModuleProvider.this.provide(dependencyType);

        } catch (NoStrategyFoundException e2) {
          final UnresolvedDependencyException ex =
              new UnresolvedDependencyException(type, dependencyType, e2);
          ex.addSuppressed(e);
          throw ex;
        }
      }
    }
  }

}
