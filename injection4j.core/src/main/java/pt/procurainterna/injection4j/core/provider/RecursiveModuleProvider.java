package pt.procurainterna.injection4j.core.provider;

import java.util.Optional;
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
    final Optional<Strategy<T>> searchResult = module.strategyFor(type);

    if (searchResult.isEmpty()) {
      if (Provider.class.equals(type)) {
        return (T) this;
      }

      throw new NoStrategyFoundException(type);
    }

    final Strategy<T> strategy = searchResult.get();

    return strategy.execute(new SelfAsFetcher<>(type));
  }

  private class SelfAsFetcher<T> implements Fetcher {

    private final Class<T> type;

    private SelfAsFetcher(final Class<T> type) {
      this.type = type;
    }

    @Override
    public <D> D fetch(final Class<D> dependencyType) {
      try {
        return provide(dependencyType);

      } catch (final NoStrategyFoundException e) {
        throw new UnresolvedDependencyException(type, dependencyType, e);
      }
    }
  }

}
