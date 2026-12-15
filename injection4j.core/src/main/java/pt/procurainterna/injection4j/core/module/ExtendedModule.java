package pt.procurainterna.injection4j.core.module;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;

public class ExtendedModule implements Module {

  private final Module module;
  private final Module extension;

  public ExtendedModule(final Module module, final Module extension) {
    this.module = module;
    this.extension = extension;
  }

  @Override
  public <T> Optional<Binding<T>> bindingFor(final Class<T> type) {
    final Optional<Binding<T>> fromExtension = extension.bindingFor(type);
    if (fromExtension.isPresent()) {
      return fromExtension;
    }
    return module.bindingFor(type);
  }

}
