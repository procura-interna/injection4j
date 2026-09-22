package pt.procurainterna.injection4j.core.module;

import java.util.List;
import java.util.Map;

import pt.procurainterna.injection4j.core.binding.Binding;

public final class Modules {

  private Modules() {}

  public static Module fromMap(final Map<? super Class<?>, ? extends Binding<?>> map) {
    return new MapModule(map);
  }

  public static Module extend(final Module baseModule, final Module extension) {
    return new ExtendedModule(baseModule, extension);
  }

  public static Module fromList(final List<Module> moduleList) {
    return new ModulesListModule(moduleList);
  }

}
