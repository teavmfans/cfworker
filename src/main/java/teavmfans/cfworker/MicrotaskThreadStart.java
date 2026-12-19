package teavmfans.cfworker;

import org.teavm.backend.javascript.codegen.SourceWriter;
import org.teavm.backend.javascript.spi.*;
import org.teavm.model.MethodReference;
import org.teavm.platform.*;

/**
 * Starts Java threads with {@code queueMicrotask}. TeaVM starts them with {@code setTimeout(..., 0)}, and every promise answered from Java
 * ({@code JSPromise.callAsync}) starts one, so each request and each hop to a Durable Object waited for a timer: about 15 ms on Windows.
 */
final class MicrotaskThreadStart implements Generator {
    static final MethodReference
        START = new MethodReference(Platform.class, "startThread", PlatformRunnable.class, void.class),
        LAUNCH = new MethodReference(Platform.class, "launchThread", PlatformRunnable.class, void.class);

    @Override
    public void generate(GeneratorContext context, SourceWriter writer, MethodReference method) {
        writer.append("queueMicrotask(()").ws().append("=>").ws().appendFunction("$rt_threadStarter").append("(").appendMethod(LAUNCH).append(")(")
                .append(context.getParameterName(1)).append("));").softNewLine();
    }
}
