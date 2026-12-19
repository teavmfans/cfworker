package teavmfans.cfworker;

import java.util.*;
import org.teavm.backend.javascript.rendering.RenderingManager;
import org.teavm.model.*;
import org.teavm.vm.BuildTarget;
import org.teavm.vm.spi.AbstractRendererListener;

class DefaultExportRenderer extends AbstractRendererListener {
    static final String EXPOSE = "org.teavm.jso.impl.JSMethodToExpose";
    static final Set<String> HANDLERS = Set.of("fetch", "scheduled", "queue", "email", "tail");

    RenderingManager context;

    @Override
    public void begin(RenderingManager context, BuildTarget buildTarget) {
        this.context = context;
    }

    @Override
    public void complete() {
        var entry = context.getClassSource().get(context.getEntryPoint());
        if (entry == null || entry.getAnnotations().get(WorkerEntrypoint.class.getName()) == null) return;
        var handlers = handlers(entry);
        if (handlers.isEmpty()) {
            throw new IllegalStateException("@WorkerEntrypoint " + entry.getName()
                    + " has no @JSExport static method named one of " + HANDLERS);
        }
        var writer = context.getWriter();
        handlers.forEach((name, method) -> writer.startVariableDeclaration().appendFunction("$cf_" + name)
                .appendFunction("$rt_exportStaticMethod").append("(").appendMethod(method).append(")")
                .endDeclaration());
        writer.startVariableDeclaration().appendFunction("$cf_default").append("{").ws();
        var separator = "";
        for (var name : handlers.keySet()) {
            writer.append(separator).ws().append(name).append(":").ws().appendFunction("$cf_" + name);
            separator = ",";
        }
        writer.ws().append("}").endDeclaration();
        context.exportFunction("$cf_default", "default");
    }

    Map<String, MethodReference> handlers(ClassReader entry) {
        var found = new TreeMap<String, MethodReference>();
        for (var method : entry.getMethods()) {
            var exposed = method.getAnnotations().get(EXPOSE);
            if (exposed == null || !method.hasModifier(ElementModifier.STATIC)) continue;
            var name = exposed.getValue("name").getString();
            if (HANDLERS.contains(name)) found.put(name, method.getReference());
        }
        return found;
    }
}
