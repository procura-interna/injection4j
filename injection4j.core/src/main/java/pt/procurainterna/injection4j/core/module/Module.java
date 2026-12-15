package pt.procurainterna.injection4j.core.module;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;

public interface Module {

  <T> Optional<Binding<T>> bindingFor(Class<T> type);

  /**
   * Returns a module that prefers {@code extension} bindings, falling back to this module.
   */
  default Module extendedBy(final Module extension) {
    return Modules.extend(this, extension);
  }

}
