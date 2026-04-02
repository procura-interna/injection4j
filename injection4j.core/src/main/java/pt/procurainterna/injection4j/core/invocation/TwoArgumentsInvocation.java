package pt.procurainterna.injection4j.core.invocation;

@FunctionalInterface
public interface TwoArgumentsInvocation<T, A, B> {

  T invoke(A firstArgument, B secondArgument);

}
