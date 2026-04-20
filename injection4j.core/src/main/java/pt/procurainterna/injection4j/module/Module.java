package pt.procurainterna.injection4j.module;

import java.util.Map;
import java.util.List;
import pt.procurainterna.injection4j.binding.Binding;

public interface Module {

  Map<Class<?>, Binding<?>> asMap();

  List<Binding<?>> asList();

}
