package pt.procurainterna.injection4j.resolver;

import java.util.Optional;
import pt.procurainterna.injection4j.module.Module;
import pt.procurainterna.injection4j.strategy.Strategy;

public interface Resolver {

    <T> Optional<Strategy<T>> resolve(Module module, Class<T> type);

}
