package pt.procurainterna.injection4j.injector;

import pt.procurainterna.injection4j.context.Context;
import pt.procurainterna.injection4j.provider.Provider;

public class InjectorImpl implements Injector {

    private final Provider provider;
    private final Context context;

    public InjectorImpl(Provider provider, Context context) {
        this.provider = provider;
        this.context = context;
    }

    @Override
    public <T> T injected(Class<T> type) {
        return this.provider.provide(this.context, type);
    }

}
