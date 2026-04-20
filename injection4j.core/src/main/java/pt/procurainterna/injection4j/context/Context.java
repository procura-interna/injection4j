package pt.procurainterna.injection4j.context;

import pt.procurainterna.injection4j.fetcher.Fetcher;
import pt.procurainterna.injection4j.module.Module;
import pt.procurainterna.injection4j.resolver.Resolver;

public class Context {

    public final Module module;
    public final Resolver resolver;
    public final Fetcher fetcher;

    public Context(final Module module, final Resolver resolver, final Fetcher fetcher) {
        this.module = module;
        this.resolver = resolver;
        this.fetcher = fetcher;
    }

}
