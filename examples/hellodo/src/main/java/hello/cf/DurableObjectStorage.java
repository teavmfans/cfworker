package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface DurableObjectStorage extends JSObject {
    @JSProperty SqlStorage getSql();
}
