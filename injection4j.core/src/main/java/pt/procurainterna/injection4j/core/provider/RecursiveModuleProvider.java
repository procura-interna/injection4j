package pt.procurainterna.injection4j.core.provider;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.fetcher.Fetcher;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public class RecursiveModuleProvider implements Provider {

  private final Module module;

  public RecursiveModuleProvider(final Module module) {
    this.module = module;
  }

  @Override
  public <T> T provide(final Class<T> type) {
    return provide(type, this);
  }

  /**
   * Resolves {@code type} using this provider's module, but routes all dependency lookups through
   * {@code dependencySource}. This allows an outer composite provider (e.g. via
   * {@link Providers#extend(Provider, Provider)}) to supply a wider view of available bindings
   * without exposing that concern on the {@link Provider} interface.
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
