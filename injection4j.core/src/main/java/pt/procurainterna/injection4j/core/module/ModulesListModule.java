package pt.procurainterna.injection4j.core.module;

import java.util.List;
import java.util.Optional;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public class ModulesListModule implements Module {

  private final List<Module> modules;

  public ModulesListModule(List<Module> modules) {
    this.modules = modules;
  }

  @Override
  public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
    for (final Module module : modules) {
      final Optional<Strategy<T>> strategy = module.strategyFor(type);
      if (strategy.isPresent()) {
        return strategy;
      }
    }

    return Optional.empty();
  }
}
