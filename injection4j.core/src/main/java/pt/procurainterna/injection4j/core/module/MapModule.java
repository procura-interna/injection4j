package pt.procurainterna.injection4j.core.module;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;

public class MapModule implements Module {

  private final Map<? super Class<?>, ? extends Binding<?>> map;

  public MapModule(final Map<? super Class<?>, ? extends Binding<?>> map) {
    this.map = map;
  }

  public MapModule() {
    this(new HashMap<>());
  }

  @Override
  public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
    final Binding<T> binding = (Binding<T>) map.get(type);

    return Optional.ofNullable(binding);
  }

}
