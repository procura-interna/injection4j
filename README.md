# Injection4j

Validation-free, reflection-light dependency injection library for Java.

## Overview

Injection4j is a lightweight dependency injection container designed for simplicity and performance.
Unlike traditional DI frameworks that rely heavily on runtime reflection and classpath scanning
(like Spring or Guice), Injection4j focuses on explicit configuration using Java functional
interfaces.

**Key Features:**
* **Zero Configuration Magic:** No `@Inject` annotation scanning or XML files.
* **Type-Safe:** Uses `Class<T>` keys and lambda-based factories.
* **Reflection-Light:** Mostly avoids `java.lang.reflect` for instantiation, giving control back to
  the developer via `Supplier` and functional interfaces.
* **Fast Startup:** Ideal for environments where startup time matters.
* **Interface-first composition:** Prefer `Modules` / `Providers` (and `extendedBy`) over concrete
  composite types.

## Installation

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>pt.procurainterna</groupId>
    <artifactId>injection4j.core</artifactId>
    <version>1.1.0-SNAPSHOT</version>
</dependency>
```

## Usage

### 1. Define your components

```java
public class MyService {
    private final MyRepository repository;

    public MyService(MyRepository repository) {
        this.repository = repository;
    }
}
```

### 2. Build a Module

Use `MapModuleBuilder` to wire dependencies explicitly:

```java
import pt.procurainterna.injection4j.core.module.MapModuleBuilder;
import pt.procurainterna.injection4j.core.module.Module;

Module module = new MapModuleBuilder()
    .addValue(MyRepository.class, new MyRepository())
    .addInvocation(MyService.class, MyService::new, MyRepository.class)
    .build();
```

Compose modules with the facade (extension wins):

```java
import pt.procurainterna.injection4j.core.module.Modules;

Module app = Modules.extend(defaults, overrides);
// or: Module app = defaults.extendedBy(overrides);
```

### 3. Retrieve Dependencies

Build a `Provider` from a `Module` via the facade:

```java
import pt.procurainterna.injection4j.core.provider.Provider;
import pt.procurainterna.injection4j.core.provider.Providers;

Provider provider = Providers.from(module);
MyService service = provider.provide(MyService.class);
```

Compose providers the same way (extension wins). Dependency lookups from strategies go through the composite automatically — callers only use single-arg `provide(Class)`:

```java
Provider app = Providers.extend(base, overrides);
// or: Provider app = base.extendedBy(overrides);
```

## License

This project is released under the [Unlicense](https://unlicense.org/).
