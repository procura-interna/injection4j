package pt.procurainterna.injection4j.core.provider;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.fetcher.Fetcher;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class RecursiveModuleProvider implements Provider {

  private final Module module;

  RecursiveModuleProvider(final Module module) {
    this.module = module;
  }

  @Override
  public <T> T provide(final Class<T> type) {
    final Optional<Binding<T>> searchResult = module.bindingFor(type);

    if (searchResult.isEmpty()) {
      if (Provider.class.equals(type)) {
        return (T) this;
      }

      throw new NoStrategyFoundException(type);
    }

    final Strategy<? extends T> strategy = searchResult.get().strategy;

    return strategy.execute(new DependencyFetcher<>(type));
  }

  private class DependencyFetcher<T> implements Fetcher {

    private final Class<T> type;

    private DependencyFetcher(final Class<T> type) {
      this.type = type;
    }

    @Override
    public <D> D fetch(final Class<D> dependencyType) {
      try {
        return RecursiveModuleProvider.this.provide(dependencyType);

      } catch (final NoStrategyFoundException e) {
        throw new UnresolvedDependencyException(type, dependencyType, e);
      }
    }
  }

}
