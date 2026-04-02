package pt.procurainterna.injection4j.core.module;

import java.util.Optional;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public interface Module {

  <T> Optional<Strategy<T>> strategyFor(Class<T> type);

}
