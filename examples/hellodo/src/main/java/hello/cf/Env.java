package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface Env extends JSObject {
    @JSProperty("COUNTER") DurableObjectNamespace getCounter();
}
