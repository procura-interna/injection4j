package pt.procurainterna.injection4j.core.provider;

/**
 * A {@link Provider} that can resolve a type while routing its dependency lookups
 * through an explicit dependency source. This allows a composite provider (e.g.
 * {@link ExtendedProvider}) to pass itself as the dependency source so that all
 * dependencies — regardless of which side owns the root type — are resolved through
 * the full combined view.
 */
interface ContextualProvider extends Provider {

  <T> T provide(Class<T> type, Provider dependencySource);

}
