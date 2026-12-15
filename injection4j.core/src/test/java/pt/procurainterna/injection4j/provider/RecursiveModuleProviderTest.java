package pt.procurainterna.injection4j.provider;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.provider.NoStrategyFoundException;
import pt.procurainterna.injection4j.core.provider.Provider;
import pt.procurainterna.injection4j.core.provider.Providers;
import pt.procurainterna.injection4j.core.provider.UnresolvedDependencyException;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class RecursiveModuleProviderTest {

  @Test
  void from_throws_whenNoBinding() {
    final Provider provider = Providers.from(emptyModule());
    assertThrows(NoStrategyFoundException.class, () -> provider.provide(String.class));
  }

  @Test
  void from_returnsValue_whenBindingExists() {
    final Provider provider = Providers.from(bindingModule(String.class, fetcher -> "test"));
    assertEquals("test", provider.provide(String.class));
  }

  @Test
  void from_resolvesDependencies() {
    final Module module = new Module() {
      @Override
      @SuppressWarnings("unchecked")
      public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
        if (type.equals(String.class)) {
          final Strategy<String> s = fetcher -> "A" + fetcher.fetch(Integer.class);
          return Optional.of((Binding<T>) new Binding<>(String.class, s));
        }
        if (type.equals(Integer.class)) {
          final Strategy<Integer> s = fetcher -> 1;
          return Optional.of((Binding<T>) new Binding<>(Integer.class, s));
        }
        return Optional.empty();
      }
    };
    final Provider provider = Providers.from(module);
    assertEquals("A1", provider.provide(String.class));
  }

  @Test
  void from_throwsUnresolvedDependency_whenDependencyMissing() {
    final Module module = new Module() {
      @Override
      @SuppressWarnings("unchecked")
      public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
        if (type.equals(String.class)) {
          final Strategy<String> s = fetcher -> "A" + fetcher.fetch(Integer.class);
          return Optional.of((Binding<T>) new Binding<>(String.class, s));
        }
        return Optional.empty();
      }
    };
    final Provider provider = Providers.from(module);
    assertThrows(UnresolvedDependencyException.class, () -> provider.provide(String.class));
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
