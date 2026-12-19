package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface DurableObjectNamespace extends JSObject {
    DurableObjectId idFromName(String name);
    DurableObjectStub get(DurableObjectId id);
}
