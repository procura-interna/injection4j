package pt.procurainterna.injection4j.provider;

import pt.procurainterna.injection4j.context.Context;

public class ProviderImpl implements Provider {

    @Override
    public <T> T provide(Context context, Class<T> type) {
        return context.resolver.resolve(context.module, type)
                .orElseThrow(() -> new NoStrategyFoundException(type)).execute(context.fetcher);
    }

}
