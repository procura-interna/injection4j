package pt.procurainterna.injection4j.module;

import java.util.List;
import java.util.Map;
import pt.procurainterna.injection4j.ExtendedList;
import pt.procurainterna.injection4j.ExtendedMap;
import pt.procurainterna.injection4j.binding.Binding;

public class ExtendedModule implements Module {

  private final Module module;
  private final Module extension;

  public ExtendedModule(final Module module, final Module extension) {
    this.module = module;
    this.extension = extension;
  }

  @Override
  public Map<Class<?>, Binding<?>> asMap() {
    return new ExtendedMap<>(module.asMap(), extension.asMap());
  }

  @Override
  public List<Binding<?>> asList() {
    return new ExtendedList<>(module.asList(), extension.asList());
  }

}
