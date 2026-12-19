package hello;

import org.teavm.jso.*;
import hello.cf.*;

public class CounterDO {
    final DurableObjectState state;
    int instanceHits;

    @JSExport
    public CounterDO(DurableObjectState state, JSObject env) {
        this.state = state;
        state.getStorage().getSql().exec("CREATE TABLE IF NOT EXISTS hits(at INTEGER)");
    }

    @JSExport
    public Response fetch(Request request) {
        var sql = state.getStorage().getSql();
        sql.exec("INSERT INTO hits(at) VALUES (" + System.currentTimeMillis() + ")");
        var n = sql.exec("SELECT count(*) AS n FROM hits").one().getN();
        instanceHits++;
        return new Response("Java DO: stored hits=" + n + ", this instance=" + instanceHits + ", " + request.getMethod() + " " + request.getUrl());
    }
}
