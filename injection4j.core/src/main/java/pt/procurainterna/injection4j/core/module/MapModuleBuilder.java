package pt.procurainterna.injection4j.core.module;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import pt.procurainterna.injection4j.core.invocation.FiveArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.FourArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.NoArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.OneArgumentInvocation;
import pt.procurainterna.injection4j.core.invocation.SixArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.ThreeArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.TwoArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.VarargsInvocation;
import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.strategy.Strategy;

public class MapModuleBuilder implements ModuleBuilder {

  private final Map<Class<?>, Binding<?>> map = new HashMap<>();

  @Override
  public Module build() {
    return new MapModule(new HashMap<>(map));
  }

  private <T> ModuleBuilder addToMap(final Class<T> type, final Strategy<? extends T> strategy) {
    map.put(type, new Binding<>(type, strategy));
    return this;
  }

  @Override
  public <T> ModuleBuilder addStrategy(final Class<T> type, final Strategy<? extends T> strategy) {
    return addToMap(type, strategy);
  }

  @Override
  public <T> ModuleBuilder addLazySingletonStrategy(Class<T> type, Strategy<? extends T> strategy) {
    final Strategy<T> singletonStrategy = new LazySingletonStrategy<>(strategy);
    return addToMap(type, singletonStrategy);
  }

  @Override
  public <T> ModuleBuilder addValue(final Class<T> type, final T value) {
    final Strategy<T> strategy = provider -> value;
    return addToMap(type, strategy);
  }

  @Override
  public <T> ModuleBuilder addSupplier(final Class<T> type, final Supplier<? extends T> supplier) {
    final Strategy<T> strategy = provider -> supplier.get();
    return addToMap(type, strategy);
  }

  @Override
  public <T> ModuleBuilder addLazySingletonSupplier(final Class<T> type,
      final Supplier<? extends T> supplier) {
    final LazySingletonSupplier<? extends T> lazySingletonSupplier =
        new LazySingletonSupplier<>(supplier);
    final Strategy<T> strategy = provider -> lazySingletonSupplier.get();
    return addToMap(type, strategy);
  }

  @Override
  public <T> ModuleBuilder addInvocation(final Class<T> type,
      final NoArgumentsInvocation<? extends T> invocation) {
    final Strategy<T> strategy = provider -> invocation.invoke();
    return addToMap(type, strategy);
  }

  @Override
  public <T, A> ModuleBuilder addInvocation(final Class<T> type,
      final OneArgumentInvocation<? extends T, ? super A> invocation, final Class<A> argumentType) {
    final Strategy<T> strategy = provider -> {
      final A argumentValue = provider.fetch(argumentType);

      return invocation.invoke(argumentValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A> ModuleBuilder addLazySingletonInvocation(Class<T> type,
      OneArgumentInvocation<? extends T, ? super A> invocation, Class<A> argumentType) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A argumentValue = provider.fetch(argumentType);

      return invocation.invoke(argumentValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B> ModuleBuilder addInvocation(final Class<T> type,
      final TwoArgumentsInvocation<? extends T, ? super A, ? super B> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument) {
    final Strategy<T> strategy = provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);

      return invocation.invoke(firstValue, secondValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B> ModuleBuilder addLazySingletonInvocation(Class<T> type,
      TwoArgumentsInvocation<? extends T, ? super A, ? super B> invocation, Class<A> firstArgument,
      Class<B> secondArgument) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);

      return invocation.invoke(firstValue, secondValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C> ModuleBuilder addInvocation(final Class<T> type,
      final ThreeArgumentsInvocation<? extends T, ? super A, ? super B, ? super C> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument) {
    final Strategy<T> strategy = provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C> ModuleBuilder addLazySingletonInvocation(Class<T> type,
      ThreeArgumentsInvocation<? extends T, ? super A, ? super B, ? super C> invocation,
      Class<A> firstArgument, Class<B> secondArgument, Class<C> thirdArgument) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D> ModuleBuilder addInvocation(final Class<T> type,
      final FourArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument) {
    final Strategy<T> strategy = provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D> ModuleBuilder addLazySingletonInvocation(final Class<T> type,
      final FourArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D, E> ModuleBuilder addInvocation(final Class<T> type,
      final FiveArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D, ? super E> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument, final Class<E> fifthArgument) {
    final Strategy<T> strategy = provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);
      final E fifthValue = provider.fetch(fifthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue, fifthValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D, E> ModuleBuilder addLazySingletonInvocation(final Class<T> type,
      final FiveArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D, ? super E> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument, final Class<E> fifthArgument) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);
      final E fifthValue = provider.fetch(fifthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue, fifthValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D, E, F> ModuleBuilder addInvocation(final Class<T> type,
      final SixArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D, ? super E, ? super F> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument, final Class<E> fifthArgument, final Class<F> sixthArgument) {
    final Strategy<T> strategy = provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);
      final E fifthValue = provider.fetch(fifthArgument);
      final F sixthValue = provider.fetch(sixthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue, fifthValue,
          sixthValue);
    };

    return addToMap(type, strategy);
  }

  @Override
  public <T, A, B, C, D, E, F> ModuleBuilder addLazySingletonInvocation(final Class<T> type,
      final SixArgumentsInvocation<? extends T, ? super A, ? super B, ? super C, ? super D, ? super E, ? super F> invocation,
      final Class<A> firstArgument, final Class<B> secondArgument, final Class<C> thirdArgument,
      final Class<D> fourthArgument, final Class<E> fifthArgument, final Class<F> sixthArgument) {
    final Strategy<T> strategy = new LazySingletonStrategy<>(provider -> {
      final A firstValue = provider.fetch(firstArgument);
      final B secondValue = provider.fetch(secondArgument);
      final C thirdValue = provider.fetch(thirdArgument);
      final D fourthValue = provider.fetch(fourthArgument);
      final E fifthValue = provider.fetch(fifthArgument);
      final F sixthValue = provider.fetch(sixthArgument);

      return invocation.invoke(firstValue, secondValue, thirdValue, fourthValue, fifthValue,
          sixthValue);
    });

    return addToMap(type, strategy);
  }

  @Override
  public <T, A> ModuleBuilder addUnsafeInvocation(final Class<T> type,
      final VarargsInvocation<? extends T, ? super A> invocation, final Class<A>... arguments) {
    final Strategy<T> strategy = provider -> {

      final A[] values;
      if (arguments.length > 0) {
        values = (A[]) java.lang.reflect.Array.newInstance(arguments[0], arguments.length);
      } else {
        values = (A[]) new Object[0];
      }
      for (int i = 0, limit = values.length; i < limit; i++) {
        values[i] = provider.fetch(arguments[i]);
      }

      return invocation.invoke(values);
    };

    return addToMap(type, strategy);
  }
}
