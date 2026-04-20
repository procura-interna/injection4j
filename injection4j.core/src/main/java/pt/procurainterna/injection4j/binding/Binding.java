package pt.procurainterna.injection4j.binding;

import java.util.Objects;
import pt.procurainterna.injection4j.strategy.Strategy;

public final class Binding<T> {

    public final Class<T> type;
    public final Strategy<? extends T> strategy;

    public Binding(Class<T> type, Strategy<? extends T> strategy) {
        this.type = Objects.requireNonNull(type);
        this.strategy = Objects.requireNonNull(strategy);
    }

}
