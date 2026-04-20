package pt.procurainterna.injection4j.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pt.procurainterna.injection4j.binding.Binding;

public class MapModule implements Module {

  private final Map<? super Class<?>, Binding<?>> map;

  public MapModule(final Map<? super Class<?>, Binding<?>> map) {
    this.map = map;
  }

  @Override
  public Map<Class<?>, Binding<?>> asMap() {
    return (Map<Class<?>, Binding<?>>) map;
  }

  @Override
  public List<Binding<?>> asList() {
    return new ArrayList<>(map.values());
  }

}
