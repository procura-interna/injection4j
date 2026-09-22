package pt.procurainterna.injection4j.module;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import pt.procurainterna.injection4j.core.fetcher.Fetcher;
import pt.procurainterna.injection4j.core.invocation.FiveArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.FourArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.NoArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.OneArgumentInvocation;
import pt.procurainterna.injection4j.core.invocation.SixArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.ThreeArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.TwoArgumentsInvocation;
import pt.procurainterna.injection4j.core.invocation.VarargsInvocation;
import pt.procurainterna.injection4j.core.module.MapModuleBuilder;
import pt.procurainterna.injection4j.core.module.Module;
import pt.procurainterna.injection4j.core.binding.Binding;
import pt.procurainterna.injection4j.core.strategy.Strategy;

class MapModuleBuilderTest {

  @Test
  void testBuild_CreatesModule() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    builder.addValue(String.class, "test");
    
    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Optional<Binding<String>> result = module.bindingFor(String.class);
    
    assertTrue(result.isPresent());
    assertEquals("test", result.get().strategy.execute(null));
  }

  @Test
  void testAddStrategy() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final Strategy<String> strategy = fetcher -> "test";
    
    builder.addStrategy(String.class, strategy);
    
    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    assertEquals(strategy, module.bindingFor(String.class).get().strategy);
  }

  @Test
  void testAddSupplier() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final Supplier<String> supplier = () -> "supplier";
    
    builder.addSupplier(String.class, supplier);
    
    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    assertEquals("supplier", module.bindingFor(String.class).get().strategy.execute(null));
  }

  @Test
  void testAddInvocation() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final NoArgumentsInvocation<String> invocation = () -> "invocation";
    
    builder.addInvocation(String.class, invocation);
    
    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    assertEquals("invocation", module.bindingFor(String.class).get().strategy.execute(null));
  }

  @Test
  void testAddInvocation_OneArgument() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final OneArgumentInvocation<String, Integer> invocation = (i) -> "param: " + i;

    builder.addInvocation(String.class, invocation, Integer.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(Integer.class, 123));

    assertEquals("param: 123", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddInvocation_TwoArguments() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final TwoArgumentsInvocation<String, Integer, Double> invocation = (i, d) -> "params: " + i + ", " + d;

    builder.addInvocation(String.class, invocation, Integer.class, Double.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(
      Integer.class, 1,
      Double.class, 2.0
    ));

    assertEquals("params: 1, 2.0", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddInvocation_ThreeArguments() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final ThreeArgumentsInvocation<String, Integer, Double, String> invocation = (i, d, s) -> "params: " + i + ", " + d + ", " + s;

    builder.addInvocation(String.class, invocation, Integer.class, Double.class, String.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(
      Integer.class, 1,
      Double.class, 2.0,
      String.class, "3"
    ));

    assertEquals("params: 1, 2.0, 3", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddInvocation_FourArguments() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final FourArgumentsInvocation<String, Integer, Double, String, Boolean> invocation = (i, d, s, b) -> "params: " + i + ", " + d + ", " + s + ", " + b;

    builder.addInvocation(String.class, invocation, Integer.class, Double.class, String.class, Boolean.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(
      Integer.class, 1,
      Double.class, 2.0,
      String.class, "3",
      Boolean.class, true
    ));

    assertEquals("params: 1, 2.0, 3, true", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddInvocation_FiveArguments() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final FiveArgumentsInvocation<String, Integer, Double, String, Boolean, Byte> invocation = (i, d, s, b, by) -> "params: " + i + ", " + d + ", " + s + ", " + b + ", " + by;

    builder.addInvocation(String.class, invocation, Integer.class, Double.class, String.class, Boolean.class, Byte.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(
      Integer.class, 1,
      Double.class, 2.0,
      String.class, "3",
      Boolean.class, true,
      Byte.class, (byte) 4
    ));

    assertEquals("params: 1, 2.0, 3, true, 4", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddInvocation_SixArguments() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final SixArgumentsInvocation<String, Integer, Double, String, Boolean, Byte, Short> invocation = (i, d, s, b, by, sh) -> "params: " + i + ", " + d + ", " + s + ", " + b + ", " + by + ", " + sh;

    builder.addInvocation(String.class, invocation, Integer.class, Double.class, String.class, Boolean.class, Byte.class, Short.class);

    final pt.procurainterna.injection4j.core.module.Module module = builder.build();
    final Fetcher fetcher = new StubFetcher(Map.of(
      Integer.class, 1,
      Double.class, 2.0,
      String.class, "3",
      Boolean.class, true,
      Byte.class, (byte) 4,
      Short.class, (short) 5
    ));

    assertEquals("params: 1, 2.0, 3, true, 4, 5", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  @Test
  void testAddUnsafeInvocation() {
    final MapModuleBuilder builder = new MapModuleBuilder();
    final VarargsInvocation<String, Integer> invocation = (args) -> {
      int sum = 0;
      for (Integer i : args) {
        sum += i;
      }
      return "sum: " + sum;
    };

    builder.addUnsafeInvocation(String.class, invocation, Integer.class, Integer.class, Integer.class);

    final Module module = builder.build();
    // StubFetcher logic needs to handle multiple fetches of same type if implementation allows,
    // but the current MapModuleBuilder implementation calls fetch multiple times.
    // However, our StubFetcher uses a Map, which returns the same instance.
    // This is fine for this test as we just want to verify arguments are passed.
    final Fetcher fetcher = new StubFetcher(Map.of(Integer.class, 10));

    assertEquals("sum: 30", module.bindingFor(String.class).get().strategy.execute(fetcher));
  }

  private static class StubFetcher implements Fetcher {
    private final Map<Class<?>, Object> map;

    StubFetcher(Map<Class<?>, Object> map) {
      this.map = map;
    }

    @Override
    public <T> T fetch(Class<T> type) {
      return type.cast(map.get(type));
    }
  }}
