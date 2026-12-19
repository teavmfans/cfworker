package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface Request extends JSObject {
    @JSProperty String getUrl();
    @JSProperty String getMethod();
}
