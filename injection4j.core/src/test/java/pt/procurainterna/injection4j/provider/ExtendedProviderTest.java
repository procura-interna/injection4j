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
    final Provider base = constant("base");
    final Provider extension = constant("extension");

    final Provider provider = Providers.extend(base, extension);

    assertEquals("extension", provider.provide(String.class));
  }

  @Test
  void extend_fallsBackToBase_whenExtensionMisses() {
    final Provider base = constant("base");
    final Provider extension = missing();

    final Provider provider = Providers.extend(base, extension);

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
  void extend_twoArg_wrapsDependencySource() {
    final Provider extension = new Provider() {
      @Override
      public <T> T provide(final Class<T> type) {
        return provide(type, this);
      }

      @Override
      @SuppressWarnings("unchecked")
      public <T> T provide(final Class<T> type, final Provider dependencySource) {
        if (String.class.equals(type)) {
          return (T) ("x-" + dependencySource.provide(Integer.class));
        }
        throw new NoStrategyFoundException(type);
      }
    };
    final Provider outerDeps = new Provider() {
      @Override
      @SuppressWarnings("unchecked")
      public <T> T provide(final Class<T> type) {
        if (Integer.class.equals(type)) {
          return (T) Integer.valueOf(7);
        }
        throw new NoStrategyFoundException(type);
      }

      @Override
      public <T> T provide(final Class<T> type, final Provider dependencySource) {
        return provide(type);
      }
    };

    final Provider provider = Providers.extend(missing(), extension);
    assertEquals("x-7", provider.provide(String.class, outerDeps));
  }

  private static Provider constant(final String value) {
    return new Provider() {
      @Override
      @SuppressWarnings("unchecked")
      public <T> T provide(final Class<T> type) {
        return provide(type, this);
      }

      @Override
      @SuppressWarnings("unchecked")
      public <T> T provide(final Class<T> type, final Provider dependencySource) {
        if (String.class.equals(type)) {
          return (T) value;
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

      @Override
      public <T> T provide(final Class<T> type, final Provider dependencySource) {
        throw new NoStrategyFoundException(type);
      }
    };
  }
}
