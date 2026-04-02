package pt.procurainterna.injection4j.core.invocation;

@FunctionalInterface
public interface NoArgumentsInvocation<T> {

  T invoke();

}
