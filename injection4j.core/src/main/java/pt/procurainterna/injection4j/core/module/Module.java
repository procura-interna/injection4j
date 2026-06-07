package pt.procurainterna.injection4j.core.module;

import java.util.Optional;

import pt.procurainterna.injection4j.core.binding.Binding;

public interface Module {

  <T> Optional<Binding<T>> bindingFor(Class<T> type);

}
