package pt.procurainterna.injection4j.provider;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import pt.procurainterna.injection4j.core.provider.NoStrategyFoundException;
import pt.procurainterna.injection4j.core.provider.Provider;
import pt.procurainterna.injection4j.core.provider.Providers;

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
}
