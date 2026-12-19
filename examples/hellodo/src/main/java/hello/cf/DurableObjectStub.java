package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface DurableObjectStub extends JSObject {
    JSPromise<Response> fetch(Request request);
}
