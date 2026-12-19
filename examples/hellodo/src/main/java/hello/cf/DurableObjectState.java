package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface DurableObjectState extends JSObject {
    @JSProperty DurableObjectStorage getStorage();
}
