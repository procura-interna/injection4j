package pt.procurainterna.injection4j.injector;

public interface Injector {

    <T> T injected(Class<T> type);

}
