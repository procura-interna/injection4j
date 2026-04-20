package pt.procurainterna.injection4j.resolver;

import java.util.Optional;
import pt.procurainterna.injection4j.module.Module;
import pt.procurainterna.injection4j.strategy.Strategy;

public class ResolverImpl implements Resolver {

    @Override
    public <T> Optional<Strategy<T>> resolve(final Module module, final Class<T> type) {
        return Optional.ofNullable(module.asMap().get(type)).map(b -> (Strategy<T>) b.strategy);
    }

}
