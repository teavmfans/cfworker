package hello;

import org.teavm.jso.*;
import org.teavm.jso.core.*;
import hello.cf.*;

@teavmfans.cfworker.WorkerEntrypoint
@JSExportClasses({CounterDO.class})
public final class Worker {
    @JSExport
    public static void scheduled(JSObject event, Env env, JSObject ctx) {
        System.out.println("cron ran in Java");
    }

    private Worker() {}

    @JSExport
    public static JSPromise<Response> fetch(Request request, Env env, JSObject ctx) {
        var ns = env.getCounter();
        return ns.get(ns.idFromName("one")).fetch(request);
    }
}
