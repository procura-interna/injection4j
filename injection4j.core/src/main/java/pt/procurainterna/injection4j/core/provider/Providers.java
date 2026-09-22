package pt.procurainterna.injection4j.core.provider;

import pt.procurainterna.injection4j.core.module.Module;

/**
 * Facade for building {@link Provider} graphs without depending on concrete implementations.
 */
public final class Providers {

  private Providers() {}

  /**
   * Extension wins; on {@link NoStrategyFoundException} falls back to {@code base}.
   * Preserves {@link ExtendedProvider} dependency-source wrapping semantics.
   */
  public static Provider extend(final Provider base, final Provider extension) {
    return new ExtendedProvider(base, extension);
  }

  /** Provider backed by {@code module} with recursive dependency resolution. */
  public static Provider from(final Module module) {
    return new RecursiveModuleProvider(module);
  }

}
