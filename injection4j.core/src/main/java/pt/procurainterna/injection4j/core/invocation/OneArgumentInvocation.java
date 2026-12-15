package pt.procurainterna.injection4j.core.invocation;

@FunctionalInterface
public interface OneArgumentInvocation<T, A> {

  T invoke(A argument);

}
