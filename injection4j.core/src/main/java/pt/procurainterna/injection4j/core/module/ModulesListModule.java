package pt.procurainterna.injection4j.core.module;

import java.util.List;
import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;

public class ModulesListModule implements Module {

  private final List<Module> modules;

  public ModulesListModule(final List<Module> modules) {
    this.modules = modules;
  }

  @Override
  public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
    for (final Module module : modules) {
      final Optional<Binding<T>> binding = module.bindingFor(type);
      if (binding.isPresent()) {
        return binding;
      }
    }
    return Optional.empty();
  }
}
