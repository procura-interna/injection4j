package pt.procurainterna.injection4j.core.module;

import java.util.List;
import java.util.Map;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public final class Modules {

  public static Module fromMap(Map<? super Class<?>, ? extends Strategy<?>> map) {
    return new MapModule(map);
  }

  public static Module extend(Module baseModule, Module extension) {
    return new ExtendedModule(baseModule, extension);
  }

  public static Module fromList(List<Module> moduleList) {
    return new ModulesListModule(moduleList);
  }

}
