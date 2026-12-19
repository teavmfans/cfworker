# teavmfans cfworker

A TeaVM plugin that makes a Java class the entry point of a Cloudflare Worker. TeaVM emits named exports only; Workers needs `export default { fetch, scheduled, ... }`. With this jar on the classpath the plugin writes that into TeaVM's own output, so no JavaScript is written by hand.

## Use

Add the dependency next to TeaVM's, set `jsModuleType` to `ES2015`, and point `main` in `wrangler.jsonc` at TeaVM's output file.

```xml
<dependency>
    <groupId>io.github.teavmfans</groupId>
    <artifactId>teavmfans-cfworker</artifactId>
    <version>0.1-SNAPSHOT</version>
</dependency>
```

```java
@WorkerEntrypoint
@JSExportClasses({CounterDO.class})   // Durable Object classes, as usual
public final class Worker {
    @JSExport
    public static JSPromise<Response> fetch(Request request, Env env, JSObject ctx) { ... }
}
```

Handlers recognised: `fetch`, `scheduled`, `queue`, `email`, `tail`. A working example is in `examples/hellodo`.

## Why a plugin

An annotation processor can only write a second file beside TeaVM's output. A Maven step can append to the output but works for Maven builds only, and has to be told the names. A TeaVM plugin sees the compiled classes and runs inside every build tool.

## Threads

The plugin also starts Java threads with `queueMicrotask`. TeaVM starts them with `setTimeout(..., 0)`, so each request answered with a promise from Java waited for a timer first, and again at each hop to a Durable Object.

## Limits

Tested with TeaVM 0.17.0 only. The plugin relies on a few TeaVM internals: the annotation `org.teavm.jso.impl.JSMethodToExpose`, the runtime functions `$rt_exportStaticMethod` and `$rt_threadStarter`, and `Platform.startThread`, so check them when upgrading TeaVM. `queue`, `email` and `tail` are not tested.
