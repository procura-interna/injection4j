package pt.procurainterna.injection4j.module;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.module.MapModule;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class MapModuleTest {

  @Test
  void bindingFor_empty_whenMapEmpty() {
    final MapModule module = new MapModule(new HashMap<>());
    assertTrue(module.bindingFor(String.class).isEmpty());
  }

  @Test
  void bindingFor_returnsBinding_whenKeyPresent() {
    final HashMap<Class<?>, Binding<?>> map = new HashMap<>();
    final Strategy<String> strategy = fetcher -> "test";
    final Binding<String> binding = new Binding<>(String.class, strategy);
    map.put(String.class, binding);

    final MapModule module = new MapModule(map);
    final Optional<Binding<String>> result = module.bindingFor(String.class);

    assertTrue(result.isPresent());
    assertEquals(binding, result.get());
    assertEquals(strategy, result.get().strategy);
  }
}
