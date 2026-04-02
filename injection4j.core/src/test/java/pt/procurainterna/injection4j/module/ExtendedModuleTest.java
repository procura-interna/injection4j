package pt.procurainterna.injection4j.module;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import pt.procurainterna.injection4j.core.module.ExtendedModule;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class ExtendedModuleTest {

  @Test
  void testStrategyFor_PrioritizesExtension() {
    final Strategy<String> baseStrategy = fetcher -> "base";
    final Strategy<String> extensionStrategy = fetcher -> "extension";

    final pt.procurainterna.injection4j.core.module.Module
        base = new pt.procurainterna.injection4j.core.module.Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.of((Strategy<T>) baseStrategy);
      }
    };
    
    final pt.procurainterna.injection4j.core.module.Module
        extension = new pt.procurainterna.injection4j.core.module.Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.of((Strategy<T>) extensionStrategy);
      }
    };

    final ExtendedModule module = new ExtendedModule(base, extension);

    Optional<Strategy<String>> result = module.strategyFor(String.class);
    
    assertTrue(result.isPresent());
    assertEquals(extensionStrategy, result.get());
  }

  @Test
  void testStrategyFor_FallsBackToBase_WhenExtensionMisses() {
    final Strategy<String> baseStrategy = fetcher -> "base";

    final pt.procurainterna.injection4j.core.module.Module
        base = new pt.procurainterna.injection4j.core.module.Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.of((Strategy<T>) baseStrategy);
      }
    };
    final pt.procurainterna.injection4j.core.module.Module
        extension = new pt.procurainterna.injection4j.core.module.Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.empty();
      }
    };

    final ExtendedModule module = new ExtendedModule(base, extension);

    Optional<Strategy<String>> result = module.strategyFor(String.class);

    assertTrue(result.isPresent());
    assertEquals(baseStrategy, result.get());
  }

  @Test
  void testStrategyFor_ReturnsEmpty_WhenBothMiss() {
    final pt.procurainterna.injection4j.core.module.Module
        base = new pt.procurainterna.injection4j.core.module.Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.empty();
      }
    };
    final pt.procurainterna.injection4j.core.module.Module extension = new Module() {
      @Override
      public <T> Optional<Strategy<T>> strategyFor(Class<T> type) {
         return Optional.empty();
      }
    };

    final ExtendedModule module = new ExtendedModule(base, extension);

    Optional<Strategy<String>> result = module.strategyFor(String.class);

    assertTrue(result.isEmpty());
  }
}
