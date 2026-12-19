package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

@JSClass
public class Response implements JSObject {
    public Response(String body) {}
    @JSProperty public native int getStatus();
}
