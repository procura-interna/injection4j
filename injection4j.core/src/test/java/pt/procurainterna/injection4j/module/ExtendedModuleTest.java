package pt.procurainterna.injection4j.module;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.module.Modules;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class ExtendedModuleTest {

  @Test
  void bindingFor_prefersExtension() {
    final Strategy<String> baseStrategy = fetcher -> "base";
    final Strategy<String> extensionStrategy = fetcher -> "extension";

    final Module base = bindingModule(String.class, baseStrategy);
    final Module extension = bindingModule(String.class, extensionStrategy);

    final Module module = Modules.extend(base, extension);

    final Optional<Binding<String>> result = module.bindingFor(String.class);
    assertTrue(result.isPresent());
    assertEquals(extensionStrategy, result.get().strategy);
  }

  @Test
  void bindingFor_fallsBackToBase_whenExtensionMisses() {
    final Strategy<String> baseStrategy = fetcher -> "base";

    final Module base = bindingModule(String.class, baseStrategy);
    final Module extension = emptyModule();

    final Module module = Modules.extend(base, extension);

    final Optional<Binding<String>> result = module.bindingFor(String.class);
    assertTrue(result.isPresent());
    assertEquals(baseStrategy, result.get().strategy);
  }

  @Test
  void bindingFor_empty_whenBothMiss() {
    final Module module = Modules.extend(emptyModule(), emptyModule());
    assertTrue(module.bindingFor(String.class).isEmpty());
  }

  @Test
  void extendedBy_matchesModulesExtend() {
    final Strategy<String> baseStrategy = fetcher -> "base";
    final Strategy<String> extensionStrategy = fetcher -> "extension";
    final Module composed =
        bindingModule(String.class, baseStrategy)
            .extendedBy(bindingModule(String.class, extensionStrategy));
    assertEquals(extensionStrategy, composed.bindingFor(String.class).get().strategy);
  }

  private static Module emptyModule() {
    return new Module() {
      @Override
      public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
        return Optional.empty();
      }
    };
  }

  private static <T> Module bindingModule(final Class<T> type, final Strategy<T> strategy) {
    return new Module() {
      @Override
      @SuppressWarnings("unchecked")
      public <U> Optional<Binding<U>> bindingFor(final Class<U> requested) {
        if (requested.equals(type)) {
          return Optional.of((Binding<U>) new Binding<>(type, strategy));
        }
        return Optional.empty();
      }
    };
  }
}
