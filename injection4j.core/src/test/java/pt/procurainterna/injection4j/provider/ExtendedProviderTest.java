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
import pt.procurainterna.injection4j.core.strategy.Strategy;

class ExtendedProviderTest {

  @Test
  void extend_prefersExtension() {
    final Provider provider = Providers.extend(constant("base"), constant("extension"));
    assertEquals("extension", provider.provide(String.class));
  }

  @Test
  void extend_fallsBackToBase_whenExtensionMisses() {
    final Provider provider = Providers.extend(constant("base"), missing());
    assertEquals("base", provider.provide(String.class));
  }

  @Test
  void extend_throws_whenBothMiss() {
    final Provider provider = Providers.extend(missing(), missing());
    assertThrows(NoStrategyFoundException.class, () -> provider.provide(String.class));
  }

  @Test
  void extendedBy_matchesProvidersExtend() {
    final Provider provider = constant("base").extendedBy(constant("extension"));
    assertEquals("extension", provider.provide(String.class));
  }

  @Test
  void extend_dependenciesSeeComposite() {
    // Extension owns String (needs Integer); base owns Integer. Single-arg provide must still
    // resolve Integer through the composite (package-private contextual SPI).
    final Module base = binding(Integer.class, fetcher -> 7);
    final Module extension =
        binding(String.class, fetcher -> "x-" + fetcher.fetch(Integer.class));

    final Provider provider = Providers.extend(Providers.from(base), Providers.from(extension));

    assertEquals("x-7", provider.provide(String.class));
  }

  private static Provider constant(final String value) {
    return new Provider() {
      @Override
      public <T> T provide(final Class<T> type) {
        if (String.class.equals(type)) {
          return type.cast(value);
        }
        throw new NoStrategyFoundException(type);
      }
    };
  }

  private static Provider missing() {
    return new Provider() {
      @Override
      public <T> T provide(final Class<T> type) {
        throw new NoStrategyFoundException(type);
      }
    };
  }

  private static <T> Module binding(final Class<T> type, final Strategy<T> strategy) {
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
