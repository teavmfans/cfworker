package teavmfans.cfworker;

import java.lang.annotation.*;

/**
 * Marks the TeaVM main class as the Worker's default export. Each {@code @JSExport} static method
 * named after a Workers handler (fetch, scheduled, queue, email, tail) becomes a member of it.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface WorkerEntrypoint {}
