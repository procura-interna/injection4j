package pt.procurainterna.injection4j.core.invocation;

public interface VarargsInvocation<T, A> {

  T invoke(A... args);

}
